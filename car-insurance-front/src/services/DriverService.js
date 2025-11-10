import axios from "axios";

const SUBSCRIBER_API_BASE_URL = "http://localhost:8080/api/drivers/";

export function getDrivers() {
    return axios.get(SUBSCRIBER_API_BASE_URL)
  }

  export function getSearchedDrivers(text) {
    return axios.get(SUBSCRIBER_API_BASE_URL + text)
  }
