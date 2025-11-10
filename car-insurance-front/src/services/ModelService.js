import axios from "axios";
    
    export function getModels(deleted) {
        return axios.get("http://localhost:8080/api/models/?deleted=" +  Boolean(deleted).toString())
    }

    export function saveModel(model) {
        return axios.post("http://localhost:8080/api/models/",model)
    }

    export function deleteModel(id) {
        return axios.delete("http://localhost:8080/api/models/" + id)
    }

    export function restoreModel(id) {
        return axios.post("http://localhost:8080/api/models/restoreModel/" + id)
    }

    export function getModel(id) {
        return axios.get("http://localhost:8080/api/models/" + id)
    }

    export function updateModel(id, model){
        return axios.put("http://localhost:8080/api/models/" + id, model)
    }

    export function setBrand(idBrand,model){
        return axios.post("http://localhost:8080/api/models/setBrand/" + idBrand, model)
    }

    export function getModelsByBrand(idBrand){
        return axios.get("http://localhost:8080/api/models/getModelsByBrand/" + idBrand)
    }

    export function getCarsByModel(idModel){
        return axios.get("http://localhost:8080/api/models/getCars/" + idModel)
    }
