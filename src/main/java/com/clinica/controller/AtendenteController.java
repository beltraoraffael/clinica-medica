package com.clinica.controller;

import com.clinica.model.Paciente;
import com.clinica.model.Medico;
import com.clinica.model.Medicamento;
import com.clinica.model.Consulta;
import com.clinica.service.PacienteService;
import com.clinica.service.MedicoService;
import com.clinica.service.MedicamentoService;
import com.clinica.service.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/atendente")
public class AtendenteController {

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private MedicoService medicoService;

    @Autowired
    private MedicamentoService medicamentoService;

    @Autowired
    private ConsultaService consultaService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("pacientes", pacienteService.findAll());
        model.addAttribute("medicos", medicoService.findAll());
        model.addAttribute("medicamentos", medicamentoService.findAll());
        model.addAttribute("consultas", consultaService.findAll());
        return "atendente/index";
    }

    // Paciente CRUD
    @GetMapping("/paciente/novo")
    public String novoPaciente(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "atendente/paciente-form";
    }

    @PostMapping("/paciente/salvar")
    public String salvarPaciente(@ModelAttribute Paciente paciente, RedirectAttributes redirect) {
        try {
            pacienteService.save(paciente);
            redirect.addFlashAttribute("success", "Paciente salvo com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao salvar paciente: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    @GetMapping("/paciente/editar/{cpf}")
    public String editarPaciente(@PathVariable String cpf, Model model) {
        Paciente paciente = pacienteService.findById(cpf);
        if (paciente == null) return "redirect:/atendente";
        model.addAttribute("paciente", paciente);
        return "atendente/paciente-form";
    }

    @GetMapping("/paciente/deletar/{cpf}")
    public String deletarPaciente(@PathVariable String cpf, RedirectAttributes redirect) {
        try {
            pacienteService.delete(cpf);
            redirect.addFlashAttribute("success", "Paciente deletado com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao deletar paciente: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    // Medico CRUD
    @GetMapping("/medico/novo")
    public String novoMedico(Model model) {
        model.addAttribute("medico", new Medico());
        return "atendente/medico-form";
    }

    @PostMapping("/medico/salvar")
    public String salvarMedico(@ModelAttribute Medico medico, RedirectAttributes redirect) {
        try {
            medicoService.save(medico);
            redirect.addFlashAttribute("success", "Médico salvo com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao salvar médico: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    @GetMapping("/medico/editar/{crm}")
    public String editarMedico(@PathVariable String crm, Model model) {
        Medico medico = medicoService.findById(crm);
        if (medico == null) return "redirect:/atendente";
        model.addAttribute("medico", medico);
        return "atendente/medico-form";
    }

    @GetMapping("/medico/deletar/{crm}")
    public String deletarMedico(@PathVariable String crm, RedirectAttributes redirect) {
        try {
            medicoService.delete(crm);
            redirect.addFlashAttribute("success", "Médico deletado com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao deletar médico: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    // Medicamento CRUD
    @GetMapping("/medicamento/novo")
    public String novoMedicamento(Model model) {
        model.addAttribute("medicamento", new Medicamento());
        return "atendente/medicamento-form";
    }

    @PostMapping("/medicamento/salvar")
    public String salvarMedicamento(@ModelAttribute Medicamento medicamento, RedirectAttributes redirect) {
        try {
            medicamentoService.save(medicamento);
            redirect.addFlashAttribute("success", "Medicamento salvo com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao salvar medicamento: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    @GetMapping("/medicamento/editar/{codigo}")
    public String editarMedicamento(@PathVariable int codigo, Model model) {
        Medicamento medicamento = medicamentoService.findById(codigo);
        if (medicamento == null) return "redirect:/atendente";
        model.addAttribute("medicamento", medicamento);
        return "atendente/medicamento-form";
    }

    @GetMapping("/medicamento/deletar/{codigo}")
    public String deletarMedicamento(@PathVariable int codigo, RedirectAttributes redirect) {
        try {
            medicamentoService.delete(codigo);
            redirect.addFlashAttribute("success", "Medicamento deletado com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao deletar medicamento: " + e.getMessage());
        }
        return "redirect:/atendente";
    }

    // Consulta
    @GetMapping("/consulta/novo")
    public String novaConsulta(Model model) {
        model.addAttribute("consulta", new Consulta());
        model.addAttribute("pacientes", pacienteService.findAll());
        model.addAttribute("medicos", medicoService.findAll());
        return "atendente/consulta-form";
    }

    @PostMapping("/consulta/salvar")
    public String salvarConsulta(@ModelAttribute Consulta consulta,
                                 @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHora,
                                 @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHoraVolta,
                                 RedirectAttributes redirect) {
        try {
            consulta.setDataHora(dataHora);
            consulta.setDataHoraVolta(dataHoraVolta);
            consultaService.save(consulta);
            redirect.addFlashAttribute("success", "Consulta cadastrada com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao cadastrar consulta: " + e.getMessage());
        }
        return "redirect:/atendente";
    }
}