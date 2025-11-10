import axios from "axios";

    export function getZipById(id){
        return axios.get("http://localhost:8080/api/zips/getZip/" + id)
    }

