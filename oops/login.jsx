import React from 'react'

const login = () => {

    const [user, setUser] = useState("Udit");
    const [login, setLogin] = useState(false);

    const handlelogintoggle = () => {
        setLogin(!login);
    }

  return (
    <div>
      <div>
        <p>{ (login) ? (`welcome back ${user}`) : ("please login")}</p>
      </div>
            
      <button onClick={handlelogintoggle} >toggle</button>
    </div>
  )
};

export default login