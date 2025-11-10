import axios from "axios";

const CARS_API_BASE_URL = "http://localhost:8080/api/cars/";

export function getCars(deleted) {
    return axios.get("http://localhost:8080/api/cars/?deleted=" + Boolean(deleted).toString())
}

export function deleteCar(id) {
    return axios.delete("http://localhost:8080/api/cars/" + id)
}

export function restoreCar(id) {
    return axios.post("http://localhost:8080/api/cars/restoreCar/" + id)
}
export function saveCar(car) {
    return axios.post("http://localhost:8080/api/cars/",car)
}

export function updateCar(id,car) {
    return axios.put("http://localhost:8080/api/cars/" + id, car)
}

export function carGetById(id) {
    return axios.get("http://localhost:8080/api/cars/" + id)
}

export function allCars(countryId) {
    return axios.get(CARS_API_BASE_URL);
}

