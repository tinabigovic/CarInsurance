import axios from "axios";


export function pay(payment) {
    return axios.post("http://localhost:8080/api/payment/",payment)
}

export function allCardTypes() {
    return axios.get("http://localhost:8080/api/payment/")
}