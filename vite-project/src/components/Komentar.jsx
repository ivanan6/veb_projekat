import { useEffect, useState } from "react";
import { Badge, Button, Container, ListGroup } from "react-bootstrap";
import {  useParams } from "react-router-dom";
import { Form } from "react-bootstrap";
import _axios from "../axiosInstance";
import Paginacija from "./Paginacija";
import { getIme, isAuthenticated } from "../auth";
function Komentar({ currentPage, totalPages, onPageChange,setTotalPages }) {
  const { id } = useParams();
  const [komentari, setKomentari] = useState([]);
  const [autor, setAutor] = useState("");
  const [tekst, setTekst] = useState("");
  const size = 2;
  const [refreshTrigger, setRefreshTrigger] = useState(0);

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(
          `/api/comments/${id}?page=${currentPage}&size=${size}`
        );
        const { ukupno, komentari } = response.data;
        console.log(response);
        setKomentari(komentari);
        setTotalPages(Math.ceil(ukupno / size));
        setAutor(getIme())
      } catch (error) {
        console.error("greska pri dohvatu komentara:", error);
      }
    };

    fetch();
  }, [id, currentPage, refreshTrigger]);

  const lajk = async (komentarId) => {
    try {
      const resp = await _axios.patch(
        `/api/comments/${komentarId}/like?dog=${id}`
      );
      console.log(resp);
      const data = resp.data;
      setKomentari((prev) =>
        prev.map((kom) => (kom.id === data.id ? data : kom))
      );
    } catch (error) {
      console.error("greska pri like komentara:", error);
    }
  };

  const dislakj = async (komentarId) => {
    try {
      const resp = await _axios.patch(
        `/api/comments/${komentarId}/dislike?dog=${id}`
      );
      console.log(resp);
      const data = resp.data;
      setKomentari((prev) =>
        prev.map((kom) => (kom.id === data.id ? data : kom))
      );
    } catch (error) {
      console.error("greska pri dislike komentara:", error);
    }
  };

  const postavi = async (e) => {
    e.preventDefault();
    try {
      const noviKomentar = {
        name: autor,
        content: tekst,
      };
      const resp = await _axios.post(`/api/comments/${id}`, noviKomentar);
      setAutor("");
      setTekst("");
      setRefreshTrigger((prev) => prev + 1);
      //setKomentari((prev) => [resp.data, ...prev]);
    } catch (error) {
      console.error("greska pri slanju komentara:", error);
    }
  };

  return (
    <Container className="mt-4">
      <h3>Komentari</h3>
      <form onSubmit={postavi} className="mb-4">
        <Form.Group className="mb-2">
          <Form.Label>Ime autora</Form.Label>
          <Form.Control
            type="text"
            value={autor}
            onChange={(e) => setAutor(e.target.value)}
            required
            disabled = {isAuthenticated()}
          />
        </Form.Group>
        <Form.Group className="mb-2">
          <Form.Label>Tekst komentara</Form.Label>
          <Form.Control
            as="textarea"
            rows={3}
            value={tekst}
            onChange={(e) => setTekst(e.target.value)}
            required
          />
        </Form.Group>
        <Button type="submit" variant="primary">
          Dodaj komentar
        </Button>
      </form>

      <ListGroup>
        {komentari.map((komentar) => (
          <ListGroup.Item key={komentar.id}>
            <p>
              <strong>{komentar.name}</strong>
            </p>
            <p>{komentar.content}</p>
            <p>
              <Badge bg="success" className="me-2">
                {komentar.like}
              </Badge>
              <Badge bg="danger" className="me-2">
                {komentar.dislike}
              </Badge>
              <Button
                variant="outline-success"
                size="sm"
                className="me-2"
                onClick={() => lajk(komentar.id)}
              >
                Like
              </Button>
              <Button
                variant="outline-danger"
                size="sm"
                onClick={() => dislakj(komentar.id)}
              >
                Dislike
              </Button>
            </p>
          </ListGroup.Item>
        ))}
      </ListGroup>

      <Paginacija
        currentPage={currentPage}
        totalPages={totalPages}
        onPageChange={onPageChange}
      />
    </Container>
  );
}

export default Komentar;
