import { Button, Container, Form, ListGroup, Modal, Table } from "react-bootstrap";
import _axios from "../../axiosInstance";
import { useEffect, useState } from "react";
import Greske from "../../components/Greske";
import Paginacija from "../../components/Paginacija";
import { useSearchParams } from "react-router-dom";

const DogadjajE = () => {
  const [dogadjaji, setDogadjaji] = useState([]);
  const [errors, setErrors] = useState([]);
  const [totalPages, setTotalPages] = useState(1);
  const [searchParams, setSearchParams] = useSearchParams();
  const page = parseInt(searchParams.get("page")) || 1;
  const [kategorije, setKategorije] = useState([]);
  const [edit, setEdit] = useState(null);
  const kveri = searchParams.get("q") || "";


  const [size, setSize] = useState(2);
  const [showModal, setShowModal] = useState(false);
  const [noviDogadjaj, setNoviDogadjaj] = useState({
    id:"",
    title: "",
    content: "",
    datumOdrzavanja: "",
    lokacija: "",
    kategorija: "",
    tagoviTekst: "",
    maxKapacitet: "",
    author:"",
  });

  const [refreshTrigger, setRefreshTrigger] = useState(0);

  const handlePageChange = (newPage) => {
    setSearchParams({ page: newPage });
  };

  useEffect(() => {
    const fetch = async () => {
      try {
        let url = ""
        if(kveri && kveri.trim()!==""){
            url = `/api/dogadjaj/ems/pretraga?q=${encodeURIComponent(
              kveri
            )}&page=${page}&size=${size}`;
        }else{
            url = `/api/dogadjaj/ems?page=${page}&size=${size}`;
        }
        const response = await _axios.get(url);

        const { dogadjaji, ukupno } = response.data;

        setDogadjaji(dogadjaji);

        setTotalPages(Math.ceil(ukupno / size));
      } catch (error) {
        console.error("Greška pri dohvatanju kategorija:", error);
      }
    };
    fetch();

    const fetch2 = async () => {
      try {
        const response = await _axios.get(`/api/kategorije`);

        const { kategorije, ukupno } = response.data;

        setKategorije(kategorije);
      } catch (error) {
        console.error("Greška pri dohvatanju kategorija:", error);
      }
    };
    fetch2();
  }, [page, size, refreshTrigger,kveri]);


  const dodajNoviDgadjaj = async () => {
    try {
      const data = {
        title: noviDogadjaj.title,
        content: noviDogadjaj.content,
        datumOdrzavanja: noviDogadjaj.datumOdrzavanja,
        lokacija: noviDogadjaj.lokacija,
        kategorija: noviDogadjaj.kategorija,
        tagoviTekst: noviDogadjaj.tagoviTekst,
        maxKapacitet: noviDogadjaj.maxKapacitet,
        author: noviDogadjaj.author,
      };

      await _axios.post(`/api/dogadjaj/ems`, data);
      setShowModal(false);
      setNoviDogadjaj({
        title: "",
        content: "",
        datumOdrzavanja: "",
        lokacija: "",
        kategorija: "",
        tagoviTekst: "",
        maxKapacitet: "",
        author: "",
      });
      //setPage(1);
      setRefreshTrigger((prev) => prev + 1);
      setSearchParams({ page: 1 });
      
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom izmene kategorije."]);
      }
    }
  };

  const submitIzmena = async () => {
    try {
      const nova = {
        title: noviDogadjaj.title,
        content: noviDogadjaj.content,
        datumOdrzavanja: noviDogadjaj.datumOdrzavanja,
        lokacija: noviDogadjaj.lokacija,
        kategorija: noviDogadjaj.kategorija,
        tagoviTekst: noviDogadjaj.tagoviTekst,
        maxKapacitet: noviDogadjaj.maxKapacitet,
      };

      await _axios.put(`/api/dogadjaj/ems/${noviDogadjaj.id}`, nova);
      setNoviDogadjaj({
        title: "",
        content: "",
        datumOdrzavanja: "",
        lokacija: "",
        kategorija: "",
        tagoviTekst: "",
        maxKapacitet: "",
        author: "",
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

  const submitDelete = async (d) => {
    try {
      await _axios.delete(`/api/dogadjaj/ems/${d.id}`);

      setSearchParams({ page: 1 });
      setRefreshTrigger((prev) => prev + 1);
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom brisanja kategorije."]);
      }
    }
  };

  const getDogadjaj = async (id) => {
    try {
      const response = await _axios.get(`/api/dogadjaj/ems/${id}`);
      return response.data;
    } catch (error) {
        if (error.response) {
          setErrors(error.response.data.greske || ["Došlo je do greške."]);
        } else {
          setErrors(["Greška prilikom brisanja kategorije."]);
        }
        return null;
    }
  };

  const editDogadjaj = async (id) => {
    const dogadjaj = await getDogadjaj(id);
    if (dogadjaj) {
      setNoviDogadjaj({
        id:dogadjaj.id,
        title: dogadjaj.title,
        content: dogadjaj.content,
        datumOdrzavanja: dogadjaj.datumOdrzavanja,
        lokacija: dogadjaj.lokacija,
        kategorija: dogadjaj.kategorija,
        tagoviTekst: dogadjaj.tagoviTekst,
        maxKapacitet: dogadjaj.maxKapacitet,
      });
      //setEditingId(id);
      setEdit(true);
      setShowModal(true);
    }
  };
  
  


  const dodajNovi = () => {
    setEdit(false);
    setShowModal(true);
  };

  const dodajNoviPodaci = (field, value) => {
    setNoviDogadjaj((prev) => ({
      ...prev,
      [field]: value,
    }));
  };

  return (
    <Container>
      {!showModal && <Greske errors={errors} onClose={() => setErrors([])} />}

      <Button variant="success" onClick={dodajNovi} className="mb-3">
        Dodaj dogadjaj
      </Button>

      <Table striped bordered hover responsive className="table-sm">
        <thead className="table-dark">
          <tr>
            <th>Naslov</th>
            <th>Vreme kreiranja</th>
            <th>Autor</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {dogadjaji.map((dogadjaj) => (
            <tr
              key={dogadjaj.id}
              style={{ cursor: "pointer" }}
              onClick={() => window.open(`/dogadjaj/${dogadjaj.id}`, "_blank")}
            >
              <td>{dogadjaj.title}</td>
              <td>{new Date(dogadjaj.vremeKreiranja).toLocaleString()}</td>
              <td>{dogadjaj.author}</td>
              <td>
                <Button
                  variant="primary"
                  size="sm"
                  className="me-2"
                  onClick={(e) => {
                    e.stopPropagation();
                    editDogadjaj(dogadjaj.id);
                    setShowModal(true);
                  }}
                >
                  Izmeni
                </Button>

                <Button
                  variant="danger"
                  size="sm"
                  onClick={(e) => {
                    e.stopPropagation();
                    submitDelete(dogadjaj);
                  }}
                >Izbrisi</Button>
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

      <Modal show={showModal} onHide={() => {
        setShowModal(false)

        setNoviDogadjaj({
          title: "",
          content: "",
          datumOdrzavanja: "",
          lokacija: "",
          kategorija: "",
          tagoviTekst: "",
          maxKapacitet: "",
          author: "",
        });
        }}>
        <Modal.Header closeButton>
          <Modal.Title>{edit ? "Izmeni" : "Dodaj"}</Modal.Title>
        </Modal.Header>
        <Modal.Body>
          <Form>
            <Form.Group>
              <Form.Label>Naslov</Form.Label>
              <Form.Control
                type="text"
                value={noviDogadjaj.title}
                onChange={(e) => dodajNoviPodaci("title", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Opis</Form.Label>
              <Form.Control
                type="text"
                value={noviDogadjaj.content}
                onChange={(e) => dodajNoviPodaci("content", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>datumOdrzavanja</Form.Label>
              <Form.Control
                type="datetime-local"
                value={noviDogadjaj.datumOdrzavanja}
                onChange={(e) =>
                  dodajNoviPodaci("datumOdrzavanja", e.target.value)
                }
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Lokacija</Form.Label>
              <Form.Control
                type="text"
                value={noviDogadjaj.lokacija}
                onChange={(e) => dodajNoviPodaci("lokacija", e.target.value)}
                required
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Kategorija</Form.Label>
              <Form.Select
                type="text"
                value={noviDogadjaj.kategorija}
                onChange={(e) => dodajNoviPodaci("kategorija", e.target.value)}
                required
              >
                <option value="">Izaberi Kategoriju</option>
                {kategorije.map((kat, idx) => (
                  <option key={idx} value={kat.nazivKategorije}>
                    {kat.nazivKategorije}
                  </option>
                ))}
              </Form.Select>
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Tagovi</Form.Label>
              <Form.Control
                type="text"
                value={noviDogadjaj.tagoviTekst}
                onChange={(e) => dodajNoviPodaci("tagoviTekst", e.target.value)}
                required
                pattern="^([a-zA-ZčćžšđČĆŽŠĐ]+)(,[a-zA-ZčćžšđČĆŽŠĐ]+)*$"
                title="Unesi tagove kao reči razdvojene zarezima (npr. sport,zabava,muzički)"
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>MAx kapacitet</Form.Label>
              <Form.Control
                type="text"
                value={noviDogadjaj.maxKapacitet}
                onChange={(e) =>
                  dodajNoviPodaci("maxKapacitet", e.target.value)
                }
              />
            </Form.Group>
          </Form>
        </Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShowModal(false)}>
            Otkaži
          </Button>
          <Button
            variant="primary"
            onClick={edit ? submitIzmena : dodajNoviDgadjaj}
          >
            Sačuvaj
          </Button>
        </Modal.Footer>
      </Modal>
    </Container>
  );
};

export default DogadjajE;
