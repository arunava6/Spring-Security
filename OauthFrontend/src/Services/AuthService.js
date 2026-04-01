import axios from "axios";


const BASE_URL= "http://localhost:8080/auth"

export const signup=async(item)=>{
    return await axios.post(`${BASE_URL}/signup`,item)
}

export const login=async(item)=>{
    return await axios.post(`${BASE_URL}/login`,item)
}

