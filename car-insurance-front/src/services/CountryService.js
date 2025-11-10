import axios from "axios";

    export function getCountries(deleted) {
        return axios.get("http://localhost:8080/api/country/?deleted=" + Boolean(deleted).toString());
    }

     export function  deleteCountry(id) {
        return  axios.delete("http://localhost:8080/api/country/" + id)
    }

     export function  saveCountry(country) {
        return axios.post("http://localhost:8080/api/country/", country)
    }

     export function getCountryById(id) {
        return axios.get("http://localhost:8080/api/country/" + id)
    }

    export function updateCountry(id,country) {
        return axios.put("http://localhost:8080/api/country/" + id, country)
    }

    export function getCitiesByCountry(id){
        return axios.get("http://localhost:8080/api/country/getCities/" + id)
    }

    export function restoreCountry(id){
        return axios.delete("http://localhost:8080/api/country/restoreCountry/" + id)
    }

