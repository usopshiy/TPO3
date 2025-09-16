const { defineConfig } = require('cypress');
const allureWriter = require('@shelex/cypress-allure-plugin/writer');

module.exports = defineConfig({
  e2e: {
    baseUrl: 'https://gold-birds.shop/',
    specPattern: 'cypress/test/*.spec.js',
    setupNodeEvents(on, config) {
      allureWriter(on, config);
      return config;
    }
  },
  env: {
    supportFile: 'cypress/support/e2e.js',
    allure: true
  }
})