import { lazy, useState, useEffect, Suspense } from "react";
//import './App.css'
import Navigacija from "./components/Navigacija";
import {
  BrowserRouter as Router,
  Routes,
  Route,
  Navigate,
} from "react-router-dom";

import { Spinner } from "react-bootstrap";
// import Dogadjaj from "./pages/Dogadjaj";
// import Kategorija from "./pages/Kategorija";
 import Pretraga from "./pages/Pretraga";
// import MaxReaction from "./components/MaxReaction";
import { getRole, isAuthenticated } from "./auth";
// import Prijava from "./pages/Prijava";
// import DogadjajE from "./pages/admin_and_event_c/DogadjajE";
// import Users from "./pages/admin_and_event_c/Users";


const Pocetna = lazy(() => import("./pages/Pocetna"));
const Najposeceniji = lazy(() => import("./pages/Najposeceniji"));
const Kategorije = lazy(() => import("./pages/Kategorije"));
const Dogadjaj = lazy(() => import("./pages/Dogadjaj"));
const Kategorija = lazy(() => import("./pages/Kategorija"));
const MaxReaction = lazy(() => import("./components/MaxReaction"));
const KategorijeE = lazy(() => import("./pages/admin_and_event_c/KategorijeE"));
const Prijava = lazy(() => import("./pages/Prijava"));
const DogadjajE = lazy(() => import("./pages/admin_and_event_c/DogadjajE"));
const Users = lazy(() => import("./pages/admin_and_event_c/Users"));






function App() {
  const [isAuth, setIsAuth] = useState(isAuthenticated());
  const [count, setCount] = useState(0);
  const PrivateRoute = ({ element }) => {
    console.log(getRole())
    if (getRole() === "admin" || getRole() === "event creator")
      return isAuthenticated() ? element : <Navigate to="/login" />;
  };

  const Admin = ({ element }) => {
    console.log(getRole());
    if (getRole() === "admin")
      return isAuthenticated() ? element : <Navigate to="/login" />;
  };

  const PublicRoute = ({ element }) => {
    return isAuthenticated() ? <Navigate to="/login" /> : element;
  };

  return (
    <>
      <div className="App">
        <Router>
          <div className="app-container">
            <Navigacija isAuth={isAuth} setIsAuth={setIsAuth} />
            <main className="main-content">
              <Suspense
                fallback={
                  <Spinner animation="border" role="status">
                    <span className="visually-hidden">Loading...</span>
                  </Spinner>
                }
              >
                {!isAuth && <MaxReaction />}
                <Routes>
                  <Route path="/" element={<Pocetna />} />
                  <Route path="/najposeceniji" element={<Najposeceniji />} />
                  <Route path="/kategorije" element={<Kategorije />} />
                  <Route path="/dogadjaj/:id" element={<Dogadjaj />} />
                  <Route path="/kategorije/:id" element={<Kategorija />} />
                  <Route path="/dogadjaji/pretraga" element={<Pretraga />} />
                  <Route
                    path="/login"
                    element={<Prijava setIsAuth={setIsAuth} />}
                  />
                  <Route
                    path="/ec/kategorije"
                    element={<PrivateRoute element={<KategorijeE />} />}
                  />

                  <Route
                    path="/ec/dogadjaji"
                    element={<PrivateRoute element={<DogadjajE />} />}
                  />

                  <Route
                    path="/users"
                    element={<Admin element={<Users />} />}
                  />
                </Routes>
              </Suspense>
            </main>
          </div>
        </Router>
      </div>
    </>
  );
}

export default App;
