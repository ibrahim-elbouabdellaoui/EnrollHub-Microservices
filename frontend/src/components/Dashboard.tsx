import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api";
import Swal from "sweetalert2";

interface EnrollmentResponseDTO {
  enrollmentId: number;
  studentCnie: string;
  courseName: string;
  description : string ,
  credits : number ,
  date: string;
  deletable: boolean;
}


const Dashboard: React.FC<{ cnie: string }> = ({ cnie }) => {
  const [enrollments, setEnrollments] = useState<EnrollmentResponseDTO[]>([]);
  const [loading, setLoading] = useState(true);

  const fetchEnrollments = async () => {
    try {
      const response = await api.get(`/enrollments/student/${cnie}`);
      setEnrollments(response.data);
    } catch (error) {
      console.error("Error fetching enrollments:", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchEnrollments();
  }, [cnie]);

  const handleCancelEnrollment = async (enrollmentId: number) => {
    try {
      await api.delete(`/enrollments/${enrollmentId}`);
      // alert("Inscription annulée.");
      Swal.fire({
        icon: "success",
        title: "Succès",
        text: "Inscription annulée.",
        confirmButtonColor: "#2563eb",
      });
      fetchEnrollments();
    } catch (error) {
      console.error("Error cancelling enrollment:", error);
      // alert("Erreur lors de l'annulation.");
      Swal.fire({
        icon: "error",
        title: "Erreur",
        text: "Erreur lors de l'annulation.",
        confirmButtonColor: "#dc2626",
      });
    }
  };

  if (loading) {
    return <div className="text-center py-10">Chargement...</div>;
  }

  return (
    <div className="max-w-4xl mx-auto py-8 px-4">
      <h2 className="text-2xl font-bold mb-6 text-gray-800">Mes Inscriptions</h2>
      
      {enrollments.length === 0 ? (
        <div className="bg-white p-8 rounded-xl shadow-sm border border-gray-200 text-center">
          <p className="text-gray-500 italic mb-4">Vous n'avez aucune inscription pour le moment.</p>
          <Link to="/enroll" className="text-blue-600 hover:text-blue-800 font-medium">
            Parcourir les cours disponibles ?
          </Link>
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {enrollments.map(enrollment => (
            // <div key={enrollment.enrollmentId} className="bg-white p-5 rounded-xl shadow-sm border border-gray-200 flex flex-col justify-between">
            //   <div>
            //     <h4 className="font-bold text-lg text-blue-800 mb-1">{enrollment.courseName}</h4>
            //     <p className="text-sm text-gray-500 mb-4">Inscrit le : {new Date(enrollment.date).toLocaleDateString()}</p>
            //   </div>
            //   <button
            //     onClick={() => handleCancelEnrollment(enrollment.enrollmentId)}
            //     disabled={!enrollment.deletable}
            //     className={`py-2 px-4 rounded-lg font-medium transition-colors ${
            //       enrollment.deletable 
            //         ? 'bg-red-50 text-red-600 hover:bg-red-100 border border-red-200' 
            //         : 'bg-gray-100 text-gray-400 cursor-not-allowed border border-gray-100'
            //     }`}
            //   >
            //     {!enrollment.deletable ? 'Annulation impossible (> 24h)' : 'Annuler l\'inscription'}
            //   </button>
            // </div>
            <div
              key={enrollment.enrollmentId}
              className="bg-white p-5 rounded-xl shadow-sm border border-gray-200 flex flex-col justify-between"
            >
              <div>
                <h4 className="font-bold text-lg text-blue-800 mb-1">
                  {enrollment.courseName}
                </h4>

                <p className="text-sm text-gray-600 mb-2">
                  <span className="font-medium">Crédits :</span> {enrollment.credits}
                </p>

                <p className="text-sm text-gray-700 mb-3">
                  {enrollment.description}
                </p>

                <p className="text-sm text-gray-500 mb-4">
                  Inscrit le : {new Date(enrollment.date).toLocaleDateString()}
                </p>
              </div>

              <button
                onClick={() => handleCancelEnrollment(enrollment.enrollmentId)}
                disabled={!enrollment.deletable}
                className={`py-2 px-4 rounded-lg font-medium transition-colors ${
                  enrollment.deletable
                    ? "bg-red-50 text-red-600 hover:bg-red-100 border border-red-200"
                    : "bg-gray-100 text-gray-400 cursor-not-allowed border border-gray-100"
                }`}
              >
                {!enrollment.deletable
                  ? "Annulation impossible (> 24h)"
                  : "Annuler l'inscription"}
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};



export default Dashboard ;