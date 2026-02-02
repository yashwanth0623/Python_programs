const rates = {
    USD: { INR: 83.2, EUR: 0.92, GBP: 0.79 },
    INR: { USD: 0.012, EUR: 0.011, GBP: 0.0095 },
    EUR: { USD: 1.09, INR: 90.7, GBP: 0.86 },
    GBP: { USD: 1.26, INR: 105.3, EUR: 1.16 }
  };
  
  function convertCurrency() {
    const amount = parseFloat(document.getElementById("amount").value);
    const from = document.getElementById("from").value;
    const to = document.getElementById("to").value;
  
    if (isNaN(amount) || amount <= 0) {
      document.getElementById("result").innerText = "Please enter a valid amount.";
      return;
    }
  
    if (from === to) {
      document.getElementById("result").innerText = `Same currency: ${amount.toFixed(2)} ${to}`;
      return;
    }
  
    const rate = rates[from][to];
    const converted = amount * rate;
  
    document.getElementById("result").innerText = `${amount.toFixed(2)} ${from} = ${converted.toFixed(2)} ${to}`;
  }
  