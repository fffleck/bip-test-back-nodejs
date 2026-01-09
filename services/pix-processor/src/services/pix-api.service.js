const axios = require('axios');

exports.tryStartProcessing = async (pixId) => {
  try {
    await axios.patch(
      `http://pix-api-java:8080/pix/${pixId}/start-processing`
    );
    return true;
  } catch (err) {
    if (err.response?.status === 409) {
      return false;
    }
    throw err;
  }
};

exports.updateStatus = async (pixId, status) => {
  await axios.patch(
    `http://pix-api-java:8080/pix/${pixId}/status`,
    { status }
  );
};
