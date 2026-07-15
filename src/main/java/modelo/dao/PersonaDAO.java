package modelo.dao;

import modelo.entities.Persona;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    private static List<Persona> personas;

    public PersonaDAO() {
    	if (personas == null) {
            personas = new ArrayList<>();

            Persona p1 = new Persona();
            p1.setId(1);
            p1.setNombre("Juan Pérez");
            p1.setCedula("0102030405");
            p1.setEdad(25);

            Persona p2 = new Persona();
            p2.setId(2);
            p2.setNombre("María López");
            p2.setCedula("1102030406");
            p2.setEdad(30);

            Persona p3 = new Persona();
            p3.setId(3);
            p3.setNombre("Carlos García");
            p3.setCedula("2203040507");
            p3.setEdad(40);

            personas.add(p1);
            personas.add(p2);
            personas.add(p3);
        }
    }

    public void create(Persona p) {
        personas.add(p);
    }


    public void update(Persona p) {
    	 for (int i = 0; i < personas.size(); i++) {
			if(personas.get(i).getId() == p.getId())
			{
				personas.get(i).setNombre(p.getNombre());
				personas.get(i).setCedula(p.getCedula());
				personas.get(i).setEdad(p.getEdad());
			}
    	 }
	}


    public void delete(int id) {
		 for (int i = 0; i < personas.size(); i++) {
				if(personas.get(i).getId() == id)
				{
					personas.remove(i);
					break;
				}
		 }
    }

    public Persona getByCedula(String cedula) {

    	for (Persona p : personas) {
			if (p.getCedula().equals(cedula)) {
				return p;
			}
		}
		return null;
	}


    public List<Persona> getAll() {
    	return personas;
    }

}