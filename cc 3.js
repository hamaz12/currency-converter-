// Currency Converter Application
document.addEventListener('DOMContentLoaded', function() {
    // DOM Elements
    const amountInput = document.getElementById('amount');
    const fromCurrencySelect = document.getElementById('from-currency');
    const toCurrencySelect = document.getElementById('to-currency');
    const convertBtn = document.getElementById('convert-btn');
    const swapBtn = document.getElementById('swap-currencies');
    const resultDiv = document.getElementById('result');
    const rateInfoDiv = document.getElementById('rate-info');
    const convertedAmountDiv = document.getElementById('converted-amount');
    const conversionTextDiv = document.getElementById('conversion-text');
    const lastUpdatedDiv = document.getElementById('last-updated');
    const backBtn = document.getElementById('back-btn');
    const converterCard = document.querySelector('.converter-card');
    const loadingOverlay = document.getElementById('loading-overlay');

    // API Configuration
    const API_KEY = 'YOUR_API_KEY'; // Replace with your actual API key
    const API_URL = `https://v6.exchangerate-api.com/v6/${API_KEY}/latest/USD`;
    const CURRENCY_LIST_URL = `https://v6.exchangerate-api.com/v6/${API_KEY}/codes`;

    // State variables
    let exchangeRates = {};
    let currencies = [];
    let lastUpdated = new Date();

    // Initialize the application
    initApp();

    // Initialize the application
    async function initApp() {
        showLoading();
        try {
            // Fetch currency list
            await fetchCurrencies();
            
            // Fetch exchange rates
            await fetchExchangeRates();
            
            // Populate currency dropdowns
            populateCurrencyDropdowns();
            
            // Set default currencies
            setDefaultCurrencies();
            
            // Update the conversion result
            updateConversionResult();
        } catch (error) {
            console.error('Error initializing app:', error);
            showError('Failed to load currency data. Please try again later.');
        } finally {
            hideLoading();
        }
        
        // Set up event listeners
        setupEventListeners();
    }

    // Fetch list of available currencies
    async function fetchCurrencies() {
        try {
            const response = await fetch(CURRENCY_LIST_URL);
            const data = await response.json();
            
            if (data.result === 'success') {
                currencies = data.supported_codes.map(code => ({
                    code: code[0],
                    name: code[1]
                }));
            } else {
                throw new Error(data['error-type'] || 'Failed to fetch currencies');
            }
        } catch (error) {
            console.error('Error fetching currencies:', error);
            // Fallback to a basic list if API fails
            currencies = [
                { code: 'USD', name: 'United States Dollar' },
                { code: 'EUR', name: 'Euro' },
                { code: 'GBP', name: 'British Pound' },
                { code: 'JPY', name: 'Japanese Yen' },
                { code: 'AUD', name: 'Australian Dollar' },
                { code: 'CAD', name: 'Canadian Dollar' },
                { code: 'CHF', name: 'Swiss Franc' },
                { code: 'CNY', name: 'Chinese Yuan' },
                { code: 'INR', name: 'Indian Rupee' }
            ];
            showError('Using limited currency list due to API error');
        }
    }

    // Fetch exchange rates
    async function fetchExchangeRates() {
        try {
            const response = await fetch(API_URL);
            const data = await response.json();
            
            if (data.result === 'success') {
                exchangeRates = data.conversion_rates;
                lastUpdated = new Date(data.time_last_update_utc);
                updateLastUpdatedText();
            } else {
                throw new Error(data['error-type'] || 'Failed to fetch exchange rates');
            }
        } catch (error) {
            console.error('Error fetching exchange rates:', error);
            // Fallback to some hardcoded rates if API fails
            exchangeRates = {
                USD: 1,
                EUR: 0.85,
                GBP: 0.73,
                JPY: 110.25,
                AUD: 1.35,
                CAD: 1.26,
                CHF: 0.92,
                CNY: 6.45,
                INR: 74.50
            };
            lastUpdated = new Date();
            showError('Using cached exchange rates due to API error');
        }
    }

    // Populate currency dropdowns with options
    function populateCurrencyDropdowns() {
        // Clear existing options
        fromCurrencySelect.innerHTML = '';
        toCurrencySelect.innerHTML = '';
        
        // Add options for each currency
        currencies.forEach(currency => {
            const option1 = document.createElement('option');
            option1.value = currency.code;
            option1.textContent = `${currency.code} - ${currency.name}`;
            fromCurrencySelect.appendChild(option1);
            
            const option2 = document.createElement('option');
            option2.value = currency.code;
            option2.textContent = `${currency.code} - ${currency.name}`;
            toCurrencySelect.appendChild(option2);
        });
    }

    // Set default currencies (USD to EUR)
    function setDefaultCurrencies() {
        const usdIndex = currencies.findIndex(c => c.code === 'USD');
        const eurIndex = currencies.findIndex(c => c.code === 'EUR');
        
        if (usdIndex !== -1 && eurIndex !== -1) {
            fromCurrencySelect.selectedIndex = usdIndex;
            toCurrencySelect.selectedIndex = eurIndex;
        }
    }

    // Update the conversion result display
    function updateConversionResult() {
        const amount = parseFloat(amountInput.value) || 0;
        const fromCurrency = fromCurrencySelect.value;
        const toCurrency = toCurrencySelect.value;
        
        // Check if we have the necessary rates
        if (!exchangeRates[fromCurrency] || !exchangeRates[toCurrency]) {
            resultDiv.textContent = 'Rate not available';
            rateInfoDiv.textContent = '';
            return;
        }
        
        // Calculate the conversion rate
        const rate = (exchangeRates[toCurrency] / exchangeRates[fromCurrency]).toFixed(6);
        const convertedAmount = (amount * rate).toFixed(2);
        
        // Update the display
        resultDiv.textContent = `${amount} ${fromCurrency} = ${convertedAmount} ${toCurrency}`;
        rateInfoDiv.textContent = `1 ${fromCurrency} = ${rate} ${toCurrency}`;
        
        // Store values for the back of the card
        convertedAmountDiv.textContent = convertedAmount;
        conversionTextDiv.textContent = `${amount} ${fromCurrency} = ${convertedAmount} ${toCurrency}`;
    }

    // Update the "last updated" text
    function updateLastUpdatedText() {
        const now = new Date();
        const diffInMinutes = Math.floor((now - lastUpdated) / (1000 * 60));
        
        let text;
        if (diffInMinutes < 1) {
            text = 'Rates updated: Just now';
        } else if (diffInMinutes < 60) {
            text = `Rates updated: ${diffInMinutes} minute${diffInMinutes === 1 ? '' : 's'} ago`;
        } else {
            const diffInHours = Math.floor(diffInMinutes / 60);
            text = `Rates updated: ${diffInHours} hour${diffInHours === 1 ? '' : 's'} ago`;
        }
        
        lastUpdatedDiv.textContent = text;
    }

    // Swap the from and to currencies
    function swapCurrencies() {
        const temp = fromCurrencySelect.value;
        fromCurrencySelect.value = toCurrencySelect.value;
        toCurrencySelect.value = temp;
        updateConversionResult();
        
        // Add animation class
        swapBtn.classList.add('swapping');
        setTimeout(() => {
            swapBtn.classList.remove('swapping');
        }, 300);
    }

    // Flip the card to show conversion result
    function flipCard() {
        converterCard.classList.add('flipped');
    }

    // Flip the card back to input form
    function flipCardBack() {
        converterCard.classList.remove('flipped');
    }

    // Show loading overlay
    function showLoading() {
        loadingOverlay.classList.add('active');
    }

    // Hide loading overlay
    function hideLoading() {
        loadingOverlay.classList.remove('active');
    }

    // Show error message
    function showError(message) {
        // In a real app, you might want to show this in a more visible way
        console.error(message);
        rateInfoDiv.textContent = message;
        rateInfoDiv.style.color = 'var(--error-color)';
    }

    // Set up event listeners
    function setupEventListeners() {
        // Convert button click
        convertBtn.addEventListener('click', function(e) {
            e.preventDefault();
            updateConversionResult();
            flipCard();
        });
        
        // Back button click
        backBtn.addEventListener('click', function(e) {
            e.preventDefault();
            flipCardBack();
        });
        
        // Swap button click
        swapBtn.addEventListener('click', function(e) {
            e.preventDefault();
            swapCurrencies();
        });
        
        // Input changes
        amountInput.addEventListener('input', updateConversionResult);
        fromCurrencySelect.addEventListener('change', updateConversionResult);
        toCurrencySelect.addEventListener('change', updateConversionResult);
        
        // Prevent form submission on Enter key in amount input
        amountInput.addEventListener('keydown', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                updateConversionResult();
                flipCard();
            }
        });
    }
});