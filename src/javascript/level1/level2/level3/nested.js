function matches(text, expression) {
  return new RegExp(expression).test(text);
}

function load(name) {
  return require(name);
}

function run(code) {
  return eval(code);
}

module.exports = { matches, load, run };
