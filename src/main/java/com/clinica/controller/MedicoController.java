package com.clinica.controller;

import com.clinica.model.Consulta;
import com.clinica.model.Prontuario;
import com.clinica.model.Receituario;
import com.clinica.model.ItemReceituario;
import com.clinica.model.Medico;
import com.clinica.service.ConsultaService;
import com.clinica.service.ProntuarioService;
import com.clinica.service.MedicamentoService;
import com.clinica.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/medico")
public class MedicoController {

    @Autowired
    private ConsultaService consultaService;

    @Autowired
    private ProntuarioService prontuarioService;

    @Autowired
    private MedicamentoService medicamentoService;

    @Autowired
    private MedicoService medicoService;

    @GetMapping("/login")
    public String login() {
        return "medico/login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String crm, @RequestParam String senha,
                          HttpSession session, RedirectAttributes redirect) {
        try {
            Medico medico = medicoService.login(crm, senha);
            if (medico != null) {
                session.setAttribute("medicoLogado", medico);
                return "redirect:/medico/dashboard";
            } else {
                redirect.addFlashAttribute("error", "CRM ou senha inválidos!");
                return "redirect:/medico/login";
            }
        } catch (Exception e) {
            // Se houver erro de coluna ou banco, captura aqui e evita o Whitelabel 500
            redirect.addFlashAttribute("error", "Erro interno no servidor ao autenticar: " + e.getMessage());
            return "redirect:/medico/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/medico/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Medico medico = (Medico) session.getAttribute("medicoLogado");
        if (medico == null) return "redirect:/medico/login";

        List<Consulta> consultasPendentes = consultaService.findNaoRealizadasByMedico(medico.getCrm());
        model.addAttribute("consultasPendentes", consultasPendentes);
        model.addAttribute("medico", medico);
        return "medico/dashboard";
    }

    @GetMapping("/consulta/{codigo}")
    public String visualizarConsulta(@PathVariable int codigo, HttpSession session, Model model) {
        Medico medico = (Medico) session.getAttribute("medicoLogado");
        if (medico == null) return "redirect:/medico/login";

        Consulta consulta = consultaService.findById(codigo);
        if (consulta == null || !consulta.getMedicoCrm().equals(medico.getCrm())) {
            return "redirect:/medico/dashboard";
        }

        Prontuario prontuarioExistente = prontuarioService.findByConsultaCodigo(codigo);

        model.addAttribute("consulta", consulta);
        model.addAttribute("prontuarioExistente", prontuarioExistente);
        model.addAttribute("medicamentos", medicamentoService.findAll());

        if (prontuarioExistente == null) {
            Prontuario novoProntuario = new Prontuario();
            novoProntuario.setConsultaCodigo(codigo);
            Receituario receituario = new Receituario();
            receituario.setItens(new ArrayList<>());
            novoProntuario.setReceituario(receituario);
            model.addAttribute("prontuario", novoProntuario);
        } else {
            model.addAttribute("prontuario", prontuarioExistente);
        }

        return "medico/consulta-detalhe";
    }

    @PostMapping("/prontuario/salvar")
    public String salvarProntuario(@ModelAttribute Prontuario prontuario,
                                   @RequestParam(required = false) boolean temReceituario,
                                   @RequestParam(required = false) List<Integer> medicamentoCodigos,
                                   @RequestParam(required = false) List<Integer> dosagens,
                                   @RequestParam(required = false) List<Integer> intervalos,
                                   @RequestParam(required = false) List<String> observacoesItens,
                                   HttpSession session,
                                   RedirectAttributes redirect) {
        Medico medico = (Medico) session.getAttribute("medicoLogado");
        if (medico == null) return "redirect:/medico/login";

        try {
            if (temReceituario && medicamentoCodigos != null && !medicamentoCodigos.isEmpty()) {
                Receituario receituario = new Receituario();
                List<ItemReceituario> itens = new ArrayList<>();

                for (int i = 0; i < medicamentoCodigos.size(); i++) {
                    if (medicamentoCodigos.get(i) != null && medicamentoCodigos.get(i) > 0) {
                        ItemReceituario item = new ItemReceituario();
                        item.setMedicamentoCodigo(medicamentoCodigos.get(i));
                        item.setDosagem(dosagens != null && i < dosagens.size() ? dosagens.get(i) : 0);
                        item.setIntervaloEntreDoses(intervalos != null && i < intervalos.size() ? intervalos.get(i) : 0);
                        item.setObservacao(observacoesItens != null && i < observacoesItens.size() ? observacoesItens.get(i) : "");
                        itens.add(item);
                    }
                }
                receituario.setItens(itens);
                prontuario.setReceituario(receituario);
            }

            prontuarioService.save(prontuario, temReceituario);
            redirect.addFlashAttribute("success", "Prontuário registrado com sucesso!");

        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Erro ao salvar prontuário: " + e.getMessage());
        }

        return "redirect:/medico/dashboard";
    }

    @GetMapping("/consultas-realizadas")
    public String consultasRealizadas(HttpSession session, Model model) {
        Medico medico = (Medico) session.getAttribute("medicoLogado");
        if (medico == null) return "redirect:/medico/login";

        List<Consulta> consultasRealizadas = consultaService.findRealizadasByMedico(medico.getCrm());
        model.addAttribute("consultas", consultasRealizadas);
        model.addAttribute("medico", medico);
        return "medico/consultas-realizadas";
    }

    @GetMapping("/prontuario/ver/{consultaCodigo}")
    public String verProntuario(@PathVariable int consultaCodigo, HttpSession session, Model model) {
        Medico medico = (Medico) session.getAttribute("medicoLogado");
        if (medico == null) return "redirect:/medico/login";

        Consulta consulta = consultaService.findById(consultaCodigo);
        if (consulta == null || !consulta.getMedicoCrm().equals(medico.getCrm()) || !consulta.isRealizada()) {
            return "redirect:/medico/dashboard"; // Corrigido o redirect padrão caso falhe a validação
        }

        Prontuario prontuario = prontuarioService.findByConsultaCodigo(consultaCodigo);
        model.addAttribute("consulta", consulta);
        model.addAttribute("prontuario", prontuario);
        return "medico/prontuario-detalhe";
    }
}