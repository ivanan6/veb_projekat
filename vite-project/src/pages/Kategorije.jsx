import { Container, ListGroup } from "react-bootstrap";
import _axios from "../axiosInstance";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

const Kategorije = () => {
  const [kategorije, setKategorije] = useState([]);
  const navigate = useNavigate()

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get(`/api/kategorije`);
        console.log(response);
        const {kategorije,ukuono} = response.data
        setKategorije(kategorije);
      } catch (error) {
        console.error("greska:", error);
      }
    };
    fetch()
  }, []);
  return (
    <Container>
      <ListGroup>
        {kategorije.map((kategorija) => (
          <ListGroup.Item
            key={kategorija.nazivKategorije}
            style={{ cursor: "pointer" }}
            onClick={() => {
              navigate(`/kategorije/${kategorija.nazivKategorije}`);
            }}
          >
            <strong>
              {kategorija.nazivKategorije}
            </strong>
          </ListGroup.Item>
        ))}
      </ListGroup>
    </Container>
  );
};

export default Kategorije;
