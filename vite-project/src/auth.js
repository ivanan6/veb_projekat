export const isAuthenticated = () => {
  const jwt = localStorage.getItem("jwt");
  if (!jwt) return false;

  try {
    const parts = jwt.split(".");
    if (parts.length !== 3) return false; 

    const payload = JSON.parse(atob(parts[1]));

    //if (!payload.exp) return false; 

    //return Date.now() < payload.exp * 1000; 
    return true;
  } catch (error) {
    console.error("Greška pri dekodiranju JWT tokena:", error);
    return false; 
  }
};

export const getRole = () => {
  const jwt = localStorage.getItem("jwt");
  if (!jwt) return null;
  try {
    const parts = jwt.split(".");
    if (parts.length !== 3) return null;
    const payload = JSON.parse(atob(parts[1]));
    return payload.tip;
  } catch (error) {
    console.error("Greška pri dekodiranju JWT tokena:", error);
    return null;
  }
};

export const getIme = () => {
  const jwt = localStorage.getItem("jwt");
  if (!jwt) return null;
  try {
    const parts = jwt.split(".");
    if (parts.length !== 3) return null;
    const payload = JSON.parse(atob(parts[1]));
    return payload.ime;
  } catch (error) {
    console.error("Greška pri dekodiranju JWT tokena:", error);
    return null;
  }
};
export const logout = (navigate) => {
  localStorage.removeItem("jwt");
  navigate("/login");
};
