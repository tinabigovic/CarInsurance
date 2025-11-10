import axios from "axios";


    export function getAddresses(deleted) {
        return axios.get("http://localhost:8080/api/addresses/?deleted=" + Boolean(deleted).toString())
    }

    export function deleteAddress(id) {
        return axios.delete("http://localhost:8080/api/addresses/" + id)
    }

    export function saveAddress(address) {
        return axios.post("http://localhost:8080/api/addresses/",address )
    }

    export function getAddressById(id) {
        return axios.get("http://localhost:8080/api/addresses/" + id)
    }

    export function updateAddress(id, address){
        return axios.put("http://localhost:8080/api/addresses/" + id, address)
    }

    export function restoreAddress(id){
        return axios.post("http://localhost:8080/api/addresses/restoreAddress/" + id)
    }

const ADDRESSES_API_BASE_URL = "http://localhost:8080/api/addresses/";

export function getAddressesByCityId(cityId) {
    return axios.get(ADDRESSES_API_BASE_URL + "cityId/" + cityId);
}

