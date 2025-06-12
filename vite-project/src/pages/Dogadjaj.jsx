import { useEffect, useState } from "react";
import { Badge, Button, Container, ListGroup, Modal } from "react-bootstrap";
import { useNavigate, useParams, useSearchParams } from "react-router-dom";
import _axios from "../axiosInstance";
import { Spinner } from "react-bootstrap";
import Komentar from "../components/Komentar";
import { getRole, isAuthenticated } from "../auth";
import Greske from "../components/Greske";

const Dogadjaj = () => {
  const { id } = useParams();
  const [dogadjaj, setDogadjaj] = useState(null);
  const [likeKlik, setLikeKlik] = useState(false);
  const [dislikeKlik, setDislikeKlik] = useState(false);
  const [srodni, setSrodni] = useState([]);
  const navigate = useNavigate();
  const [dijalog, setDijalog] = useState(false);
  const [tag_dogadjaji, setTag] = useState([]);
  const[totalPages, setTotalPages] = useState(1);
  const [searchParams, setSearchParams] = useSearchParams();
  const page = parseInt(searchParams.get("page")) || 1;
  const [max, setMax] = useState(0);
  const [brojPrijava, setBrojPrijava] = useState(0);

const [errors, setErrors] = useState([]);
  const handlePageChange = (newPage) => {
    setSearchParams({ page: newPage });
  };

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(`/api/dogadjaj/public/${id}`);
        console.log(response);
        setDogadjaj(response.data);
        if (response.data.maxKapacitet!==null) 
          setMax(response.data.maxKapacitet);
      } catch (error) {
        console.error("greska:", error);
      }
    };
    fetch();

    const fetch2 = async () => {
      try {
        const response = await _axios.get(`/api/dogadjaj/public/more/${id}`);
        console.log(response);
        setSrodni(response.data);
      } catch (error) {
        console.error("greska:", error);
      }
    };
    fetch2();
    const fetch3 = async () => {
      try {
        const response = await _axios.get(`/api/rsvp/${id}`);
        console.log(response);
        setBrojPrijava(response.data);
      } catch (error) {
        console.error("greska:", error);
      }
    };
    fetch3();
  }, [id]);

  const lajk = async () => {
    if (likeKlik) return;
    try {
      const resp = await _axios.patch(`/api/dogadjaj/public/${id}/like`);
      setDogadjaj((prev) => resp.data);
      setLikeKlik(true);
    } catch (error) {
      console.error("greska pri like:", error);
    }
  };

  const dislajk = async () => {
    if (dislikeKlik) return;
    try {
      const resp = await _axios.patch(`/api/dogadjaj/public/${id}/dislike`);
      setDogadjaj(resp.data);
      //setDogadjaj((prev) => ({ ...prev, dislikeCount: prev.dislikeCount + 1 }))
      setDislikeKlik(true);
    } catch (error) {
      console.error("greska pri dislike:", error);
    }
  };

  const istitag = async (naziv) => {
    try {
      const resp = await _axios.get(`/api/tag/${naziv}`);
      setTag(resp.data);
     setDijalog(true)
    } catch (error) {
      console.error("greska pri dislike:", error);
    }
  };

  const prijava = async () => {
    try {
      const resp = await _axios.post(`/api/dogadjaj/public/${id}/prijava`);
      setMax(prev => {prev-1});
      setBrojPrijava(resp.data)
    } catch (error) {
      if (error.response) {
        setErrors(error.response.data.greske || ["Došlo je do greške."]);
      } else {
        setErrors(["Greška."]);
      }
    }
  };





  if (!dogadjaj) {
    return (
      <Container className="event">
        <Spinner animation="border" role="status">
          <span className="visually-hidden">Loading...</span>
        </Spinner>
      </Container>
    );
  }

  return (
    <Container className="event">
      <Greske errors={errors} onClose={() => setErrors([])} />
      <h1>{dogadjaj.title}</h1>
      <p>
        <strong>Opis:</strong> {dogadjaj.content}
      </p>
      <p>
        <strong>Datum i vreme održavanja:</strong>{" "}
        {new Date(dogadjaj.datumOdrzavanja).toLocaleString()}
      </p>
      <p>
        <strong>Lokacija:</strong> {dogadjaj.lokacija}
      </p>
      {/* <p>
        <strong>Datum kreiranja:</strong>{" "}
        {new Date(dogadjaj.vremeKreiranja).toLocaleString()}
      </p> */}
      <p>
        <strong>Autor:</strong> {dogadjaj.author}
      </p>
      <p>
        <strong>Kategorija:</strong> {dogadjaj.kategorija}
      </p>
      <p>
        <strong>Tagovi:</strong>{" "}
        {dogadjaj.tagoviLista.map((tag, index) => (
          <Badge
            bg="secondary"
            key={index}
            className="me-1"
            onClick={() => istitag(tag)}
          >
            {tag}
          </Badge>
        ))}
      </p>
      <p>
        <strong>Broj poseta:</strong> {dogadjaj.brojPosetioca}
      </p>
      <p>
        <strong>Like:</strong> {dogadjaj.likeCount}{" "}
        <Button
          variant="success"
          size="sm"
          className="me-2"
          onClick={lajk}
          disabled={likeKlik}
        >
          Like
        </Button>
      </p>
      <p>
        <strong>Dislike:</strong> {dogadjaj.dislikeCount}{" "}
        <Button
          variant="danger"
          size="sm"
          onClick={dislajk}
          disabled={dislikeKlik}
        >
          Dislike
        </Button>
      </p>

      {isAuthenticated && getRole() === "user" && (
        
        <Button onClick={prijava} disabled={max === 0}>
          prijavi se (
          {dogadjaj.maxKapacitet === null
            ? "max"
            : dogadjaj.maxKapacitet}
          /{brojPrijava})
        </Button>
      )}

      <Komentar
        currentPage={page}
        totalPages={totalPages}
        onPageChange={handlePageChange}
        setTotalPages={setTotalPages}
      />

      <h4>Procitaj jos...</h4>
      <ListGroup>
        {srodni.map((dogadjaj) => (
          <ListGroup.Item
            key={dogadjaj.id}
            style={{ cursor: "pointer" }}
            onClick={() => navigate(`/dogadjaj/${dogadjaj.id}`)}
          >
            <strong>
              {dogadjaj.title} - {dogadjaj.content}{" "}
            </strong>
          </ListGroup.Item>
        ))}
      </ListGroup>

      <div
        className="modal show"
        style={{ display: "block", position: "initial" }}
      >
        <Modal show={dijalog} onHide={() => setDijalog(false)}>
          <Modal.Header closeButton>
            <Modal.Title>Drugi dogadjaji</Modal.Title>
          </Modal.Header>

          <Modal.Body>
            <ListGroup>
              {tag_dogadjaji.map((dogadjaj) => (
                <ListGroup.Item
                  key={dogadjaj.id}
                  style={{ cursor: "pointer" }}
                  onClick={() => {
                    setDijalog(false);
                    navigate(`/dogadjaj/${dogadjaj.id}`);
                  }}
                >
                  <strong>
                    {dogadjaj.title} - {dogadjaj.content}{" "}
                  </strong>
                </ListGroup.Item>
              ))}
            </ListGroup>
          </Modal.Body>

          <Modal.Footer>
            <Button variant="secondary" onClick={() => setDijalog(false)}>
              Close
            </Button>
          </Modal.Footer>
        </Modal>
      </div>
    </Container>
  );
};

export default Dogadjaj;
