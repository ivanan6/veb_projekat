import { useEffect, useState } from "react";
import { ListGroup } from "react-bootstrap";
import _axios from "../axiosInstance";
import { useNavigate } from "react-router-dom";

const MaxReaction = () => {
  const [topDogadjaji, setTopDogadjaji] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    const fetch = async () => {
      try {
        const response = await _axios.get("/api/dogadjaj/public/max_reactions");
        setTopDogadjaji(response.data);
      } catch (error) {
        console.error("Greska pri fetchu najvise reakcija:", error);
      }
    };
    fetch();
  }, []);

  return (
    <div
      style={{
        position: "fixed",
        bottom: "20px",
        right: "20px",
        width: "200px",
        zIndex: 999,
        backgroundColor: "white",
        border: "1px solid #ccc",
        borderRadius: "8px",
        padding: "10px",
        boxShadow: "0 2px 8px rgba(0,0,0,0.2)",
      }}
    >
      <h6 style={{ marginBottom: "10px", fontWeight: "bold" }}>
        Najviše reakcija
      </h6>
      <ListGroup>
        {topDogadjaji.map((dogadjaj) => (
          <ListGroup.Item
            key={dogadjaj.id}
            style={{ cursor: "pointer", fontSize: "0.9rem" }}
            onClick={() => navigate(`/dogadjaj/${dogadjaj.id}`)}
          >
            {dogadjaj.title}
          </ListGroup.Item>
        ))}
      </ListGroup>
    </div>
  );
};

export default MaxReaction;
