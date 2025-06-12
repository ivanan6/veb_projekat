import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import _axios from "../axiosInstance"; // Axios instanca
import Greske from "../components/Greske";
import { getRole } from "../auth";

const Prijava = ({setIsAuth }) => {
  const [email, setUsername] = useState("");
  const [lozinka, setPassword] = useState("");
  //const [errorMessage, setErrorMessage] = useState("");
  const navigate = useNavigate();
  const [errors, setErrors] = useState([]);

  const login = async (event) => {
    event.preventDefault();
    try {
      const response = await _axios.post("/api/users/login", {
        email,
        lozinka,
      });
      console.log(response);
      localStorage.setItem("jwt", response.data.jwt);
      setIsAuth(true)
      if(getRole()==="user")
        navigate("/")
      else
        navigate("/ec/dogadjaji");
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || [error.response.data.message]);
      } else {
        setErrors(["Neispravno korisničko ime ili lozinka!"]);
      }
    }
  };
  /** Potpuno analogna stvar, koriscenjem Promise-a
   * const login = (event) => {
   *     event.preventDefault();
   *
   *     _axios.post('/api/users/login', { username, password })
   *         .then(response => {
   *             localStorage.setItem('jwt', response.data.jwt);
   *             navigate('/subjects');
   *         })
   *         .catch(error => {
   *             setErrorMessage('Neispravno korisničko ime ili lozinka!');
   *             console.error('Login failed', error);
   *         });
   * };
   */

  return (
    <div className="container d-flex justify-content-center align-items-center vh-100">
      <div className="col-md-4">
        <div className="card p-4 shadow">
          <h2 className="text-center mb-4">Prijava</h2>

          <Greske errors={errors} onClose={() => setErrors([])} />

          <form onSubmit={login}>
            <div className="mb-3">
              <input
                type="text"
                className="form-control"
                placeholder="Unesite korisničko ime"
                value={email}
                onChange={(e) => setUsername(e.target.value)}
                required
              />
            </div>

            <div className="mb-3">
              <input
                type="password"
                className="form-control"
                placeholder="Unesite lozinku"
                value={lozinka}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </div>

            <button type="submit" className="btn btn-primary w-100">
              Prijavi se
            </button>
          </form>
        </div>
      </div>
    </div>
  );
};

export default Prijava;
