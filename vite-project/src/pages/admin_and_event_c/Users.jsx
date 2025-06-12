import {
  Button,
  Container,
  Form,
  FormSelect,
  ListGroup,
  Modal,
  Table,
} from "react-bootstrap";
import _axios from "../../axiosInstance";
import { useEffect, useState } from "react";
import Greske from "../../components/Greske";
import Paginacija from "../../components/Paginacija";
import { useSearchParams } from "react-router-dom";

const Users = () => {
  const [users, setUsers] = useState([]);
  const [errors, setErrors] = useState([]);
  const [totalPages, setTotalPages] = useState(1);
  const [searchParams, setSearchParams] = useSearchParams();
  const page = parseInt(searchParams.get("page")) || 1;
  const [edit, setEdit] = useState(null);
  const [potvrdaSifre, setPotvrdaSifre] = useState("");

  const [size, setSize] = useState(2);
  const [showModal, setShowModal] = useState(false);
  const [noviUser, setNoviUser] = useState({
    id: "",
    ime: "",
    prezime: "",
    sifra: "",
    email: "",
    status: "",
    role: "",
  });

  const [refreshTrigger, setRefreshTrigger] = useState(0);

  const handlePageChange = (newPage) => {
    setSearchParams({ page: newPage });
  };

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(
          `/api/users?page=${page}&size=${size}`
        );

        const { users, ukupno } = response.data;

        setUsers(users);

        setTotalPages(Math.ceil(ukupno / size));
      } catch (error) {
        console.error("Greška pri dohvatanju usera:", error);
      }
    };
    fetch();
  }, [page, size, refreshTrigger]);

  const dodajNoviUser = async () => {
    try {
      const data = {
        ime: noviUser.ime,
        prezime: noviUser.prezime,
        sifra: noviUser.sifra,
        email: noviUser.email,
        status: noviUser.status,
        role: noviUser.role,
      };

      const resp = await _axios.post(`/api/users/add`, data);
      setUsers((prev) => [resp.data, ...prev]);
      setShowModal(false);
      setNoviUser({
        id: "",
        ime: "",
        prezime: "",
        sifra: "",
        email: "",
        status: "",
        role: "",
      });
      setSearchParams({ page: 1 });
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom izmene usera."]);
      }
    }
  };

  const submitIzmena = async () => {
    try {
      const nova = {
        id:noviUser.id,
        ime: noviUser.ime,
        prezime: noviUser.prezime,
        email: noviUser.email,
        role: noviUser.role,
      };

      await _axios.put(`/api/users`, nova);
      setNoviUser({ 
        ime: "",
        prezime: "",
        sifra: "",
        email: "",
      });
      setShowModal(false);
      setRefreshTrigger((prev) => prev + 1);
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom izmene kategorije."]);
      }
    }
  };

  const editUser = async (user) => {
    setNoviUser({
    id:user.id,
      ime: user.ime,
      prezime: user.prezime,
      email: user.email,
      role: user.role,
    });
    //setEditingId(id);
    setEdit(true);
    setShowModal(true);
  };

  const dodajNovi = () => {
    setEdit(false);
    setShowModal(true);
  };

  const dodajNoviPodaci = (field, value) => {
    setNoviUser((prev) => ({
      ...prev,
      [field]: value,
    }));
  };

  const promeniStatus = async (user)=>{
    try {

        await _axios.patch(`/api/users/${user.id}/status?status=${!user.status}`);
        setRefreshTrigger((prev) => prev + 1);
      } catch (error) {
        if (error.response) {
          setErrors(error.response.data.greske || ["Došlo je do greške."]);
        } else {
          setErrors(["Greška prilikom izmene kategorije."]);
        }
      }

  }

  return (
    <Container>
      {!showModal && <Greske errors={errors} onClose={() => setErrors([])} />}

      <Button variant="success" onClick={dodajNovi} className="mb-3">
        Dodaj korisnika
      </Button>

      <Table striped bordered hover responsive className="table-sm">
        <thead className="table-dark">
          <tr>
            <th>Ime</th>
            <th>Prezime</th>
            <th>Email</th>
            <th>Tip korisnika</th>
            <th>Izmeni</th>
            <th>Aktiviraj/Deaktiviraj</th>
          </tr>
        </thead>
        <tbody>
          {users.map((user) => (
            <tr key={user.id} style={{ cursor: "pointer" }}>
              <td>{user.ime}</td>
              <td>{user.prezime}</td>
              <td>{user.email}</td>
              <td>
                <p>{user.role}</p>
              </td>
              <td>
                <Button
                  variant="primary"
                  size="sm"
                  className="me-2"
                  onClick={(e) => {
                    e.stopPropagation();
                    editUser(user);
                    setShowModal(true);
                  }}
                >
                  Izmeni
                </Button>
              </td>
              <td>
                {user.role === "event creator" && (
                  <div>
                    {user.status ? (
                      <Button
                        onClick={(e) => {
                          e.stopPropagation();
                          promeniStatus(user);
                        }}
                      >
                        Deaktiviraj
                      </Button>
                    ) : (
                      <Button
                        onClick={(e) => {
                          e.stopPropagation();
                          promeniStatus(user);
                        }}
                      >
                        Aktiviraj
                      </Button>
                    )}
                  </div>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </Table>

      <Paginacija
        currentPage={page}
        totalPages={totalPages}
        onPageChange={handlePageChange}
      />

      <Modal
        show={showModal}
        onHide={() => {
          setNoviUser({
            id: "",
            ime: "",
            prezime: "",
            sifra: "",
            email: "",
            status: "",
          });
          setPotvrdaSifre("");
          setShowModal(false);
        }}
      >
        <Modal.Header closeButton>
          <Modal.Title>{edit ? "Izmeni" : "Dodaj"}</Modal.Title>
        </Modal.Header>
        <Modal.Body>
          <Form>
            <Form.Group>
              <Form.Label>Ime</Form.Label>
              <Form.Control
                type="text"
                value={noviUser.ime}
                onChange={(e) => dodajNoviPodaci("ime", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Prezime</Form.Label>
              <Form.Control
                type="text"
                value={noviUser.prezime}
                onChange={(e) => dodajNoviPodaci("prezime", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>email</Form.Label>
              <Form.Control
                type="text"
                value={noviUser.email}
                onChange={(e) => dodajNoviPodaci("email", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Tip</Form.Label>
              <Form.Select
                type="text"
                value={noviUser.role}
                onChange={(e) => dodajNoviPodaci("role", e.target.value)}
                required
              >
              <option value="">-- Izaberi tip --</option>
              <option value="admin">admin</option>
              <option value="event creator">event creator</option>
              <option value="user">user</option>
              </Form.Select>
            </Form.Group>
            

            {!edit && (
              <>
                <Form.Group className="mt-2">
                  <Form.Label>Sifra</Form.Label>
                  <Form.Control
                    type="password"
                    value={noviUser.sifra}
                    onChange={(e) => dodajNoviPodaci("sifra", e.target.value)}
                    required
                  />
                </Form.Group>

                <Form.Group className="mt-2">
                  <Form.Label>Potvrda sifre</Form.Label>
                  <Form.Control
                    type="password"
                    value={potvrdaSifre}
                    onChange={(e) => setPotvrdaSifre(e.target.value)}
                    required
                    isInvalid={noviUser.sifra !== potvrdaSifre}
                  />
                  <Form.Control.Feedback type="invalid">
                    Sifre se ne poklapaju.
                  </Form.Control.Feedback>
                </Form.Group>
              </>
            )}
          </Form>
        </Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShowModal(false)}>
            Otkaži
          </Button>
          <Button
            variant="primary"
            onClick={edit ? submitIzmena : dodajNoviUser}
          >
            Sačuvaj
          </Button>
        </Modal.Footer>
      </Modal>
    </Container>
  );
};

export default Users;
