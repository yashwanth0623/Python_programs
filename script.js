function printPatternA() {
   let num = 5;
   let pattern = "";
       for (let i = 1; i <=num; i++) {
           for (let j = 1; j <= (num-i); j++) {
               pattern += "  ";
           }
           for (let k = 1; k <= i; k++) {
               pattern += "* ";
           }
           pattern += "\n";
       }
       console.log(pattern);   
   document.getElementById('patternA').innerText = pattern;
}

function printPatternB() {
   let pattern = '';
   for (let i = 1; i <= 5; i++) {
       pattern += '* '.repeat(i) + '\n';
   }
   document.getElementById('patternB').innerText = pattern;
}

function printPatternC() {
   let pattern = '';
   for (let i = 1; i <= 5; i++) {
       pattern += ' '.repeat(5 - i) + '* '.repeat(i) + '\n';
   }
   document.getElementById('patternC').innerText = pattern;
}

printPatternA();
printPatternB();
printPatternC();