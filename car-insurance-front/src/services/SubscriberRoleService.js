import axios from "axios";

const SUBSCRIBER_ROLE_API_BASE_URL = "http://localhost:8080/api/subscriberRole/";

export function getSubscriberRoles() {
  return axios.get(SUBSCRIBER_ROLE_API_BASE_URL);
}