import { useEffect, useState } from "react";
import { Badge, Button, Container, ListGroup, Modal, Table } from "react-bootstrap";
import { useNavigate, useParams, useSearchParams } from "react-router-dom";
import _axios from "../axiosInstance";
import { Spinner } from "react-bootstrap";
import Komentar from "../components/Komentar";
import Paginacija from "../components/Paginacija";

const Kategorija = () => {
  const { id } = useParams();
  const [dogadjaji, setDogadjaji] = useState([]);
  const navigate = useNavigate();
  const [size, setSize] = useState(4);
  const [searchParams, setSearchParams] = useSearchParams();
  const [totalPages, setTotalPages] = useState(1);
  const page = parseInt(searchParams.get("page")) || 1;
  const handlePageChange = (newPage) => {
    setSearchParams({ page: newPage });
  };

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(`/api/kategorije/${id}?page=${page}&size=${size}`);
        const{dogadjaji, ukupno} = response.data;
        console.log(response.data);
        setDogadjaji(dogadjaji);
        setTotalPages(Math.ceil(ukupno/size))
      } catch (error) {
        console.error("greska:", error);
      }
    };
    fetch();

  }, [id,page]);

 

  
  if (!dogadjaji) {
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
      <Table striped bordered hover responsive className="table-sm">
        <thead className="table-dark">
          <tr>
            <th>Naslov</th>
            <th>Opis</th>
            <th>Vreme kreiranja</th>
          </tr>
        </thead>
        <tbody>
          {dogadjaji.map((dogadjaj) => (
            <tr
              key={dogadjaj.id}
              style={{ cursor: "pointer" }}
              onClick={() => navigate(`/dogadjaj/${dogadjaj.id}`)}
            >
              <td>{dogadjaj.title}</td>
              <td>{dogadjaj.content}</td>
              <td>{new Date(dogadjaj.vremeKreiranja).toLocaleString()}</td>
            </tr>
          ))}
        </tbody>
      </Table>
      <Paginacija currentPage={page} totalPages={totalPages} onPageChange={handlePageChange}/>
    </Container>
  );
};

export default Kategorija;
