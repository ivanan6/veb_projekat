import { Alert } from "react-bootstrap";

const Greske = ({ errors, onClose }) => {
  if (!errors || errors.length === 0) return null;

  return (
    <Alert variant="danger" onClose={onClose} dismissible>
      <Alert.Heading>Greške</Alert.Heading>
      <ul>
        {errors.map((err, index) => (
          <li key={index}>{err}</li>
        ))}
      </ul>
    </Alert>
  );
};

export default Greske;
