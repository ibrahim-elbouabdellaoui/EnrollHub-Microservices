import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api";
import Swal from "sweetalert2";

interface Course {
  id: number;
  title: string;
  description: string;
  credits: number;
  enrolledCount: number;
}

const EnrollmentForm: React.FC<{ cnie: string }> = ({ cnie }) => {
  const [courses, setCourses] = useState<Course[]>([]);
  const [searchQuery, setSearchQuery] = useState('');
  // const [debouncedQuery] = useDebounce(searchQuery, 300);
  const [enrollingId, setEnrollingId] = useState<number | null>(null);
  const navigate = useNavigate();

  useEffect(() => {
    const fetchCourses = async () => {
      try {
        const response = await api.get('/courses');
        
        // Mocking the enrolledCount for the UI since the backend doesn't send it yet.
        // We set id=3 to be full (count=3) just to show you the "Complet" disabled button design.
        // const coursesWithCount = response.data.map((c: Course) => ({
        //   ...c,
        //   enrolledCount: c.id === 3 ? 3 : 0 
        // }));
        
        setCourses(response.data);
      } catch (error) {
        console.error("Error fetching courses:", error);
      }
    };
    fetchCourses();
  }, []);

  const handleEnroll = async (courseId: number) => {
    setEnrollingId(courseId);
    try {
      await api.post('/enrollments', {
        cnie: cnie,
        courseId: courseId
      });
      // alert(`Inscription réussie !`);
      // await Swal.fire({
      //   icon: "success",
      //   title: "Inscription réussie",
      //   text: "Vous êtes maintenant inscrit à ce cours.",
      //   confirmButtonText: "OK",
      //   confirmButtonColor: "#2563eb",
      // });
      Swal.fire({
        toast: true,
        position: "top-end",
        icon: "success",
        title: "Inscription réussie",
        showConfirmButton: false,
        timer: 3000,
        timerProgressBar: true,
      });
      navigate('/');
    } catch (error) {
      console.error("Error enrolling:", error);
      // alert("Erreur lors de l'inscription. (Le cours est plein ou vous y étes déjé inscrit).");
      // await Swal.fire({
      //   icon: "error",
      //   title: "Échec de l'inscription",
      //   text: "Le cours est complet ou vous y êtes déjà inscrit.",
      //   confirmButtonText: "Fermer",
      //   confirmButtonColor: "#dc2626",
      // });
      Swal.fire({
        toast: true,
        position: "top-end",
        icon: "error",
        title: "Le cours est complet ou déjà inscrit",
        showConfirmButton: false,
        timer: 4000,
        timerProgressBar: true,
      });
    } finally {
      setEnrollingId(null);
    }
  };

  const filteredCourses = courses.filter(course =>
    course.title?.toLowerCase().includes(searchQuery.toLowerCase()) ||
    course.description?.toLowerCase().includes(searchQuery.toLowerCase())
  );
  // useEffect(() => {

  //   const searchCourses = async () => {
  //     try {

  //       if (searchQuery.trim() === "") {
  //         const response = await api.get("/courses");
  //         setCourses(response.data);
  //         return;
  //       }

  //       const response = await api.get(
  //         `/courses/search?q=${searchQuery}`
  //       );

  //       setCourses(response.data);

  //     } catch (error) {
  //       console.error(error);
  //     }
  //   };

  //   const timeout = setTimeout(searchCourses, 300);

  //   return () => clearTimeout(timeout);

  // }, [searchQuery]);

  // useEffect(() => {

  //   const searchCourses = async () => {

  //     try {

  //       if (debouncedQuery.trim() === "") {

  //         const response = await api.get("/courses");
  //         setCourses(response.data);
  //         return;
  //       }

  //       const response = await api.get(
  //         `/courses/search?q=${debouncedQuery}`
  //       );

  //       setCourses(response.data);

  //     } catch (error) {
  //       console.error(error);
  //     }
  //   };

  //   searchCourses();

  // }, [debouncedQuery]);



  return (
    <div className="max-w-6xl mx-auto py-10 px-4">
      
      {/* Header & Filter */}
      <div className="mb-10 flex flex-col md:flex-row md:items-end md:justify-between gap-6">
        <div>
          <h2 className="text-3xl font-extrabold text-gray-900 tracking-tight">Découvrir les cours</h2>
          <p className="text-gray-500 mt-2 text-lg">Trouvez et inscrivez-vous aux cours qui vous intéressent.</p>
        </div>
        
        <div className="relative w-full md:w-96">
          <div className="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
            <svg className="h-5 w-5 text-gray-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
          </div>
          <input
            type="text"
            placeholder="Rechercher par titre ou mot-clé..."
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            className="w-full pl-11 pr-4 py-3.5 bg-white border border-gray-200 rounded-xl focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-shadow shadow-sm text-gray-700"
          />
        </div>
      </div>

      {/* Course Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
        {filteredCourses.length > 0 ? (
          filteredCourses.map(course => {
            const count = course.enrolledCount || 0;
            const isFull = count >= 3;

            return (
              <div 
                key={course.id} 
                className="bg-white rounded-2xl shadow-sm hover:shadow-xl transition-all duration-300 transform hover:-translate-y-1.5 border border-gray-100 flex flex-col overflow-hidden group"
              >
                <div className="p-6 flex-grow flex flex-col">
                  <div className="flex justify-between items-start mb-5">
                    {/* Badge Credits */}
                    <span className="bg-indigo-50 text-indigo-700 text-xs font-bold px-3 py-1.5 rounded-full border border-indigo-100 shadow-sm">
                     {course.credits || 0} Crédits
                    </span>
                    {/* Badge Inscrits */}
                    <span className={`text-xs font-bold px-3 py-1.5 rounded-full border shadow-sm ${
                      isFull 
                        ? 'bg-red-50 text-red-700 border-red-100' 
                        : 'bg-emerald-50 text-emerald-700 border-emerald-100'
                    }`}>
                       {count}/3 Inscrits
                    </span>
                  </div>
                  
                  <h3 className="text-xl font-bold text-gray-800 mb-3 group-hover:text-blue-600 transition-colors">
                    {course.title}
                  </h3>
                  
                  <p className="text-gray-600 text-sm leading-relaxed line-clamp-3 mb-4">
                    {course.description || "Aucune description détaillée n'est disponible pour ce cours."}
                  </p>
                </div>
                
                <div className="px-6 pb-6 mt-auto">
                  <button
                    onClick={() => handleEnroll(course.id)}
                    disabled={isFull || enrollingId === course.id}
                    className={`w-full py-3.5 px-4 rounded-xl font-semibold transition-all duration-200 shadow-sm flex justify-center items-center ${
                      isFull
                        ? 'bg-gray-100 text-gray-400 cursor-not-allowed border border-gray-200'
                        : enrollingId === course.id
                          ? 'bg-blue-400 text-white cursor-wait'
                          : 'bg-blue-600 hover:bg-blue-700 text-white hover:shadow-md active:transform active:scale-95'
                    }`}
                  >
                    {enrollingId === course.id ? (
                      <span className="flex items-center gap-2">
                        <svg className="animate-spin h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                          <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                          <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                        </svg>
                        Inscription en cours...
                      </span>
                    ) : isFull ? (
                      'Complet'
                    ) : (
                      "S'inscrire au cours"
                    )}
                  </button>
                </div>
              </div>
            );
          })
        ) : (
          <div className="col-span-full py-16 text-center bg-gray-50 rounded-2xl border-2 border-dashed border-gray-300">
            <svg className="mx-auto h-12 w-12 text-gray-400 mb-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1} d="M9.172 16.172a4 4 0 015.656 0M9 10h.01M15 10h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
            <p className="text-gray-500 text-lg font-medium">Aucun cours ne correspond à votre recherche.</p>
            <p className="text-gray-400 mt-1">Essayez de modifier vos mots-clés.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default EnrollmentForm;
