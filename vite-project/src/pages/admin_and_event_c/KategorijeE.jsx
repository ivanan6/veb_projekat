import { Button, Container, Form, ListGroup, Modal } from "react-bootstrap";
import _axios from "../../axiosInstance";
import { useEffect, useState } from "react";
import Greske from "../../components/Greske";
import Paginacija from "../../components/Paginacija";
import { useSearchParams } from "react-router-dom";


const KategorijeE = () => {
  const [kategorije, setKategorije] = useState([]);
  const [errors, setErrors] = useState([]);
  const [totalPages, setTotalPages] = useState(1);
  const [searchParams, setSearchParams] = useSearchParams();
  // const pageFromUrl = parseInt(searchParams.get("page")) || 1;
  // const [page, setPage] = useState(pageFromUrl);
  const page = parseInt(searchParams.get("page")) || 1;

  const [size, setSize] = useState(2);
  const [showModal, setShowModal] = useState(false);
  const [novaKategorija, setNovaKategorija] = useState({
    nazivKategorije: "",
    opis: "",
  });

  const [refreshTrigger, setRefreshTrigger] = useState(0);

  const handlePageChange = (newPage) => {
    //setPage(newPage);
    setSearchParams({ page: newPage });
  };
  // useEffect(() => {
  //   const pageFromUrl = parseInt(searchParams.get("page")) || 1;
  //   setPage(pageFromUrl);
  // }, [searchParams]);
  

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(
          `/api/kategorije?page=${page}&size=${size}`
        );

        const { kategorije, ukupno } = response.data;

        setKategorije(
          kategorije.map((kat) => ({
            ...kat,
            originalIme: kat.nazivKategorije,
          }))
        );

        setTotalPages(Math.ceil(ukupno / size));
      } catch (error) {
        console.error("Greška pri dohvatanju kategorija:", error);
      }
    };
    fetch();
  }, [page, size, refreshTrigger]);

  

  const handleChange = (index, field, value) => {
    const newKategorije = [...kategorije];
    newKategorije[index][field] = value;
    setKategorije(newKategorije);
  };

  const handleSubmitNovaKategorija = async () => {
    try {
      const data = {
        nazivKategorije: novaKategorija.nazivKategorije,
        opis: novaKategorija.opis,
      };

      await _axios.post(`/api/kategorije/add`, data);
      setShowModal(false);
      setNovaKategorija({ nazivKategorije: "", opis: "" });
      //setPage(1);
      setSearchParams({ page: 1 });
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom izmene kategorije."]);
      }
    }
  };

  const handleSubmitIzmena = async (kategorija) => {
    try {
      const nova = {
        nazivKategorije: kategorija.nazivKategorije,
        opis: kategorija.opis,
      };

      await _axios.put(`/api/kategorije/${kategorija.originalIme}`, nova);
      setRefreshTrigger((prev) => prev + 1);
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška prilikom izmene kategorije."]);
      }
    }
  };

  const handleDelete = async (nazivKategorije) => {
    try {
      await _axios.delete(`/api/kategorije/${nazivKategorije}`);
      //setPage(1);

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

  const dodajNovi = () => {
    setShowModal(true);
  };

  const handleModalInputChange = (field, value) => {
    setNovaKategorija((prev) => ({
      ...prev,
      [field]: value,
    }));
  };

  return (
    <Container>
      <Greske errors={errors} onClose={() => setErrors([])} />

      <Button variant="success" onClick={dodajNovi} className="mb-3">
        Dodaj kategoriju
      </Button>

      <ListGroup>
        {kategorije.map((kategorija, index) => (
          <ListGroup.Item key={kategorija.originalIme}>
            <Form>
              <Form.Group>
                <Form.Label>Naziv Kategorije</Form.Label>
                <Form.Control
                  type="text"
                  value={kategorija.nazivKategorije}
                  onChange={(e) =>
                    handleChange(index, "nazivKategorije", e.target.value)
                  }
                />
              </Form.Group>

              <Form.Group className="mb-2">
                <Form.Label>Opis</Form.Label>
                <Form.Control
                  type="text"
                  value={kategorija.opis}
                  onChange={(e) => handleChange(index, "opis", e.target.value)}
                />
              </Form.Group>

              <Button
                variant="primary"
                onClick={() => handleSubmitIzmena(kategorija)}
                className="me-2"
              >
                Sačuvaj
              </Button>

              <Button
                variant="danger"
                onClick={() => handleDelete(kategorija.nazivKategorije)}
              >
                Obriši
              </Button>
            </Form>
          </ListGroup.Item>
        ))}
      </ListGroup>

      <Paginacija
        currentPage={page}
        totalPages={totalPages}
        onPageChange={ handlePageChange}
      />

      <Modal show={showModal} onHide={() => setShowModal(false)}>
        <Modal.Header closeButton>
          <Modal.Title>Dodaj novu kategoriju</Modal.Title>
        </Modal.Header>
        <Modal.Body>
          <Form>
            <Form.Group>
              <Form.Label>Naziv Kategorije</Form.Label>
              <Form.Control
                type="text"
                value={novaKategorija.nazivKategorije}
                onChange={(e) =>
                  handleModalInputChange("nazivKategorije", e.target.value)
                }
              />
            </Form.Group>

            <Form.Group className="mt-2">
              <Form.Label>Opis</Form.Label>
              <Form.Control
                type="text"
                value={novaKategorija.opis}
                onChange={(e) => handleModalInputChange("opis", e.target.value)}
              />
            </Form.Group>
          </Form>
        </Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShowModal(false)}>
            Otkaži
          </Button>
          <Button variant="primary" onClick={handleSubmitNovaKategorija}>
            Sačuvaj
          </Button>
        </Modal.Footer>
      </Modal>
    </Container>
  );
};

export default KategorijeE;
