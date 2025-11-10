import axios from "axios";

    export function getCities(deleted){
        return axios.get("http://localhost:8080/api/cities/?deleted=" + Boolean(deleted).toString());
    }

    export function deleteCity(id) {
        return axios.delete("http://localhost:8080/api/cities/" + id);
    }

    export function saveCity(city) {
        return axios.post("http://localhost:8080/api/cities/",city);
    }

    export function getCityById(id) {
        return axios.get("http://localhost:8080/api/cities/" + id);
    }

    export function updateCity(id,city) {
        return axios.put("http://localhost:8080/api/cities/" + id, city);
    }

    export function getZipsByCiti(id){
        return axios.get("http://localhost:8080/api/cities/getZips/" + id)
    }

    export function setContry(id, city){
        return axios.post("http://localhost:8080/api/cities/setCountry/" + id, city)
    }

    export function restoreCity(id) {
        return axios.delete("http://localhost:8080/api/cities/restoreCity/" + id)
    }

