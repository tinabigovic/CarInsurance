import axios from "axios";


    export function getBrands(deleted) {
        return axios.get("http://localhost:8080/api/brands/?deleted=" + Boolean(deleted).toString())
    }

    export function deleteBrand(id) {
        return axios.delete("http://localhost:8080/api/brands/" + id)
    }

    export function restoreBrand(id) {
        return axios.post("http://localhost:8080/api/brands/restoreBrand/" + id)
    }

    export function getBrandById(id){
        return axios.get("http://localhost:8080/api/brands/" + id)
    }

    export function updateBrand(id, brand) {
        return axios.put("http://localhost:8080/api/brands/" + id, brand)
    }

    export function saveBrand(brand) {
        return axios.post("http://localhost:8080/api/brands/", brand)
    }

    
