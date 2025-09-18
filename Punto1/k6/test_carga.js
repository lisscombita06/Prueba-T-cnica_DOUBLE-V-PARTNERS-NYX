import http from 'k6/http';
import { sleep } from 'k6';

export const options = {
  vus: 150, 
  duration: '2m', 
};

export default function () {
  // Consultar todos los productos
  http.get('https://fakestoreapi.com/products');

  // Crear un nuevo producto
  const payload = JSON.stringify({
    title: "Nuevo producto C",
    price: 239.09,
    description: "Prueba de carga",
    image: "https://tse4.mm.bing.net/th/id/OIP.WiA3kMbUY_x0fPIAfZSKigHaFS?r=0&rs=1&pid=ImgDetMain&o=7&rm=3",
    category: "electronics",
  });
const headers = { 'Content-Type': 'application/json' };
http.post('https://fakestoreapi.com/products', payload, { headers });
sleep(1);

}
