import axios from "axios";

const INSURANCE_PLAN_API_BASE_URL = "http://localhost:8080/api/insurancePlans/";

export function showBasicPlans() {
    return axios.get(INSURANCE_PLAN_API_BASE_URL + "basic");
}

export function showPremiumPlans() {
    return axios.get(INSURANCE_PLAN_API_BASE_URL + "premium");
}


