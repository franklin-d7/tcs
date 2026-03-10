package com.devsoftec.jaap.cuenta.movimiento.infrastructure.controller.reset;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoRepository;

@RestController
public final class ReporteGETController {

	private final CuentaRepository cuentaRepository;
	private final MovimientoRepository movimientoRepository;

	public ReporteGETController(CuentaRepository cuentaRepository,
			MovimientoRepository movimientoRepository) {
		this.cuentaRepository = cuentaRepository;
		this.movimientoRepository = movimientoRepository;
	}

	@GetMapping("/api/reportes")
	public ResponseEntity<?> generate(
			@RequestParam String clienteId,
			@RequestParam String fechaInicio,
			@RequestParam String fechaFin) {

		List<String> numeroCuentas = cuentaRepository.findAll().stream()
				.filter(c -> clienteId.equals(c.clienteId()))
				.map(c -> c.numeroCuenta())
				.toList();

		LocalDateTime inicio = parseDateTime(fechaInicio);
		LocalDateTime fin = parseDateTime(fechaFin);

		List<Movimiento> movimientos = movimientoRepository
				.findByCuentasAndDateRange(numeroCuentas, inicio, fin);

		List<Map<String, Object>> data = movimientos.stream().map(m -> {
			Map<String, Object> entry = new LinkedHashMap<>();
			entry.put("Fecha", m.fecha() != null ? m.fecha().toString() : "");
			entry.put("Numero Cuenta", m.numeroCuenta());
			entry.put("Tipo", m.tipoMovimiento());
			BigDecimal saldoInicial = m.saldo().subtract(m.valor());
			entry.put("Saldo Inicial", saldoInicial);
			entry.put("Movimiento", m.valor());
			entry.put("Saldo Disponible", m.saldo());
			return entry;
		}).toList();

		Map<String, Object> response = new HashMap<>();
		response.put("data", data);
		response.put("pdfBase64", "");

		return ResponseEntity.ok(response);
	}

	private LocalDateTime parseDateTime(String dateStr) {
		String s = dateStr.replaceAll("\\.\\d+Z$", "").replace("Z", "");
		if (s.length() > 19) {
			s = s.substring(0, 19);
		}
		return LocalDateTime.parse(s);
	}
}
