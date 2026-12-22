function matches(text, expression) {
  return new RegExp(expression).test(text);
}

module.exports = matches;
