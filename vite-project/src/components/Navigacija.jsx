import { Button, Col, Form, Row } from "react-bootstrap";
import Container from "react-bootstrap/Container";
import Nav from "react-bootstrap/Nav";
import Navbar from "react-bootstrap/Navbar";
import NavDropdown from "react-bootstrap/NavDropdown";
import {
  useLocation,
  useNavigate,
  Link,
  useSearchParams,
} from "react-router-dom";
import _axios from "../axiosInstance";
import { useEffect, useState } from "react";
import { getIme, getRole, isAuthenticated, logout } from "../auth";

function Navigacija({ isAuth, setIsAuth }) {
  const location = useLocation();
  const navigate = useNavigate();

  const [searchParams, setSearchParams] = useSearchParams();
  const [text, setText] = useState(searchParams.get("q") || "");

  useEffect(() => {
    setText(searchParams.get("q") || "");
  }, [searchParams]);
  const handleSubmit = (e) => {
    e.preventDefault();
    if (isAuth && getRole()!=="user") {
      navigate({
        pathname: "/ec/dogadjaji",
        search: `?q=${text}&page=1`,
      });
    }else{
      navigate({
        pathname: "dogadjaji/pretraga",
        search: `?q=${text}&page=1`,
      });
    }
  };

  return (
    <Navbar expand="lg" className="bg-body-tertiary">
      <Container fluid>
        {(getRole() === "user" || !isAuth) && (
          <Navbar.Brand as={Link} to="/">
            Pocetna
          </Navbar.Brand>
        )}

        <Navbar.Toggle aria-controls="basic-navbar-nav" />

        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            {getRole() === "user" || !isAuth ? (
              <Nav.Link
                as={Link}
                to="/najposeceniji"
                className={
                  location.pathname === "/najposeceniji" ? "active" : ""
                }
              >
                Najposeceniji
              </Nav.Link>
            ) : (
              <Nav.Link
                as={Link}
                to="/ec/dogadjaji"
                className={
                  location.pathname === "/ec/dogadjaji" ? "active" : ""
                }
              >
                Dogadjaj
              </Nav.Link>
            )}

            {isAuth && getRole() === "admin" && (
              <Nav.Link
                as={Link}
                to="/users"
                className={location.pathname === "/users" ? "active" : ""}
              >
                Korisnici
              </Nav.Link>
            )}

            {getRole() === "user" || !isAuth ? (
              <Nav.Link
                as={Link}
                to="/kategorije"
                className={location.pathname === "/kategorije" ? "active" : ""}
              >
                Kategorije
              </Nav.Link>
            ) : (
              <Nav.Link
                as={Link}
                to="/ec/kategorije"
                className={
                  location.pathname === "/ec/kategorije" ? "active" : ""
                }
              >
                Kategorije
              </Nav.Link>
            )}
          </Nav>
          <Nav className="ms-auto d-flex align-items-center">
            <div className="d-flex align-items-center ms-auto">
              { (
                <Form onSubmit={handleSubmit} className="d-flex me-4">
                  <Form.Control
                    type="text"
                    placeholder="Search"
                    value={text}
                    onChange={(e) => setText(e.target.value)}
                    className="me-2"
                  />
                  <Button type="submit">Submit</Button>
                </Form>
              )}

              {isAuth ? (
                <>
                  <span className="fw-bold me-3">{getIme()}</span>
                  <Button
                    variant="danger"
                    onClick={() => {
                      logout(navigate);
                      setIsAuth(false);
                    }}
                  >
                    Logout
                  </Button>
                </>
              ) : (
                <Button variant="success" as={Link} to="/login">
                  Login
                </Button>
              )}
            </div>
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
}

export default Navigacija;
