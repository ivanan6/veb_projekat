import { useEffect, useState } from "react";
import { Container, Table } from "react-bootstrap";
import _axios from "../axiosInstance";
import { useLocation, useNavigate, useSearchParams } from "react-router-dom";
import { isAuthenticated } from "../auth";
import Paginacija from "../components/Paginacija";

const Pretraga = () => {
  const location = useLocation();
  const queryParams = new URLSearchParams(location.search);
  const kveri = queryParams.get("q") || "";
  const [dogadjaji, setDogadjaji] = useState([]);
  const navigate = useNavigate();
  const [searchParams, setSearchParams] = useSearchParams();
  const page = parseInt(searchParams.get("page")) || 1;
  const [size, setSize] = useState(2);
  const [totalPages, setTotalPages] = useState(1);

  const handlePageChange = (newPage) => {
    setSearchParams({ page: newPage });
  };

  useEffect(() => {
      const fetch = async () => {
        try {
          if(kveri && kveri.trim()!==""){
            const response = await _axios.get(
              `/api/dogadjaj/public/pretraga?q=${kveri}&page=${page}&size=${size}`
            );
            const { dogadjaji, ukupno } = response.data;

          console.log(response);
          setDogadjaji(dogadjaji);
          setTotalPages(Math.ceil(ukupno / size));
          }
        
        } catch (error) {
          console.error("greska:", error);
        }
      };
      fetch();
    
  }, [kveri, page]);
  return (
    <Container className="py-5">
      <h1 className="mb-4 text-center">RAF Event Booker</h1>

      <Table striped bordered hover responsive className="table-sm">
        <thead className="table-dark">
          <tr>
            <th>Naslov</th>
            <th>Vreme</th>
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
              <td>{new Date(dogadjaj.vremeKreiranja).toLocaleString()}</td>
            </tr>
          ))}
        </tbody>
      </Table>

      <Paginacija
        currentPage={page}
        totalPages={totalPages}
        onPageChange={handlePageChange}
      />
    </Container>
  );
};

export default Pretraga;
