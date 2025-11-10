import axios from "axios";


const SUBSCRIBER_API_BASE_URL = "http://localhost:8080/api/subscribers/";


export function getSubscribers() {
  return axios.get(SUBSCRIBER_API_BASE_URL)
}

export function getGenders() {
  return axios.get(SUBSCRIBER_API_BASE_URL + "genders")
}

export function getMaritalStatuses() {
  return axios.get(SUBSCRIBER_API_BASE_URL + "maritalStatuses")
}

export function setAddressForSubscriber(subscriberId, addressId) {
  return axios.put(SUBSCRIBER_API_BASE_URL + "?subscriberId=" + subscriberId + "&addressId=" + addressId)
}

export function createSubscriber() {
  return axios.post(SUBSCRIBER_API_BASE_URL)
}

// probala, ali prosto ne radi catch, samo izbaci izuzetak u konzolu i tjt
// export function getSearchedSubscribers(searchText) {
//   try {
//     return axios.get(SUBSCRIBER_API_BASE_URL + "search?find=" + searchText).then((res) => {console.log(res)})
//   // } catch (err) {
//   //   return -1;
//   // }
// }

export function getSearchedSubscribers(searchText) {
  return axios.get(SUBSCRIBER_API_BASE_URL + "search?find=" + searchText).then((res) => {
    if (res.status == "404") {
      console.log("error je");
    } else {
      console.log("nije eror");
    }
    console.log(res)
    return res.data;
  }).catch((error) => {
    console.log(error)
    alert("greska");
    return [];
  })
}
