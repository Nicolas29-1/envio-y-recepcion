package pe.edu.uni.demoreceta;

import java.util.List;

public record RecetaMedica(String paciente, String medico, String fecha, List<MedicamentoItem> medicamentos) {}
