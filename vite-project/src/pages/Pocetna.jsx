import { useEffect, useState } from "react";
import { Container,Table } from "react-bootstrap"
import _axios from "../axiosInstance";
import { useNavigate } from "react-router-dom";

const Pocetna = ()=>{
    const [dogadjaji, setDogadjaji] = useState([]);
    const [selektovani, setSelected] = useState(null); 
    const navigate = useNavigate();

    useEffect(()=>{
        const fetch = async()=>{
            try{
                const response = await _axios.get("/api/dogadjaj/public/new")
                console.log(response)
                setDogadjaji(response.data)

            }catch(error){
                console.error("greska:",error)
            }
        }
        fetch();
    },[])
    return (
    <Container className="py-5">
      <h1 className="mb-4 text-center">RAF Event Booker</h1>

      <Table striped bordered hover responsive className="table-sm">
        <thead className="table-dark">
          <tr>
            <th>Naslov</th>
            <th>Vreme kreiranja</th>
            <th>Kategorija</th>
          </tr>
        </thead>
        <tbody>
          {dogadjaji.map((dogadjaj) => (
            <tr key={dogadjaj.id} style={{cursor:'pointer'}} onClick={()=>navigate(`/dogadjaj/${dogadjaj.id}`)}>
              <td>{dogadjaj.title}</td>
              <td>{new Date(dogadjaj.vremeKreiranja).toLocaleString()}</td>
              <td>{dogadjaj.kategorija}</td>
            </tr>
          ))}
        </tbody>
      </Table>
    </Container>
  );
};


export default Pocetna;