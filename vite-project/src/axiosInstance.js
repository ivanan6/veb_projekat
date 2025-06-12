import axios from 'axios';
import { useNavigate } from 'react-router-dom';

const config = {
    baseURL: 'http://localhost:8080', 
    timeout: 60000,
    headers: {
        'Content-Type': 'application/json', 
    },
};


const _axios = axios.create(config);
_axios.defaults.withCredentials = true;

_axios.interceptors.request.use(
    (request) => {
        const jwt = localStorage.getItem('jwt');
        if (jwt) {
            request.headers.Authorization = `Bearer ${jwt}`; 
        }
        return request;
    },
    (error) => {
        
        return Promise.reject(error);
    }
);


// _axios.interceptors.response.use(
//     (response) => {
        
//         return response;
//     },
//     (error) => {
//         // Ako je greška 401, preusmeri na login
//         if (error.response && error.response.status === 401) {
//             const navigate = useNavigate();
//             navigate('/login'); // Redirektovanje na login stranicu
//         }
//         return Promise.reject(error);
//     }
// );


export default _axios;
