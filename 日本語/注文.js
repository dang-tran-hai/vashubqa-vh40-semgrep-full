const fs = require('fs');

function 注文を読む(path) {
  return fs.readFileSync(path);
}

module.exports = 注文を読む;
