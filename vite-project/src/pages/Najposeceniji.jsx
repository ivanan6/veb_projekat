import { useEffect, useState } from "react";
import { Container, Table } from "react-bootstrap"
import _axios from "../axiosInstance";
import { useNavigate } from "react-router-dom";

const Najposeceniji = ()=>{
    const [dogadjaji, setDogadjaji] = useState([]);
    const [selektovani, setSelected] = useState(null);
    const navigate = useNavigate();

    useEffect(() => {
      const fetch = async () => {
        try {
          const response = await _axios.get("/api/dogadjaj/public/most_views");
          console.log(response);
          setDogadjaji(response.data);
        } catch (error) {
          console.error("greska:", error);
        }
      };
      fetch();
    }, []);
    return (
      <Container className="py-5">
        <h1 className="mb-4 text-center">RAF Event Booker</h1>

        <Table striped bordered hover responsive className="table-sm">
          <thead className="table-dark">
            <tr>
              <th>Naslov</th>
              <th>Opis</th>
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
              </tr>
            ))}
          </tbody>
        </Table>
      </Container>
    );
}

export default Najposeceniji;