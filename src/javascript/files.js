const fs = require('fs');

function readBoth(first, second) {
  return [fs.readFileSync(first), fs.readFileSync(second)];
}

function readAll(folder) {
  return fs.readdir(folder, (error, names) => {
    if (error) {
      throw error;
    }
    console.log(names.length);
  });
}

module.exports = { readBoth, readAll };
