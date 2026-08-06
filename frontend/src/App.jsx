import { useState, useEffect } from "react";
import "./App.css";


function App() {


    const [students, setStudents] = useState([]);

    const [loading, setLoading] = useState(true);



    // Get Students From Backend API

    useEffect(() => {


        fetch("http://localhost:8080/students")

            .then((response) => {

                console.log("Response Status:", response.status);

                return response.json();

            })

            .then((data) => {


                console.log("Students From Database:", data);


                setStudents(data);

                setLoading(false);


            })


            .catch((error) => {


                console.log("API Error:", error);

                setLoading(false);


            });


    }, []);





    return (


        <div>


            <h1>
                Student Management System
            </h1>



            <button>
                Add Student
            </button>




            {

                loading ?

                    <h2>
                        Loading Students...
                    </h2>

                    :



                    <table>


                        <thead>

                        <tr>

                            <th>ID</th>

                            <th>Name</th>

                            <th>Email</th>

                            <th>Course</th>

                            <th>Action</th>

                        </tr>

                        </thead>





                        <tbody>


                        {

                            students.map((student)=>(


                                <tr key={student.id}>


                                    <td>
                                        {student.id}
                                    </td>


                                    <td>
                                        {student.name}
                                    </td>


                                    <td>
                                        {student.email}
                                    </td>


                                    <td>
                                        {student.course}
                                    </td>



                                    <td>

                                        <button>
                                            Delete
                                        </button>

                                    </td>


                                </tr>


                            ))

                        }


                        </tbody>


                    </table>


            }



        </div>


    );


}


export default App;