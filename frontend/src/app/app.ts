import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BeneficioService } from './beneficio.service';
import { Beneficio } from './beneficio.model';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent implements OnInit {
  beneficios: Beneficio[] = [];
  transferencia = { fromId: null, toId: null, amount: null };
  mensagem = '';
  sucesso = false;

  constructor(private service: BeneficioService) {}

  ngOnInit() {
    this.carregarBeneficios();
  }

  carregarBeneficios() {
    this.service.listarTodos().subscribe({
      next: (dados) => this.beneficios = dados,
      error: (err) => console.error('Erro de conexão com o Backend', err)
    });
  }

  realizarTransferencia() {
    if (!this.transferencia.fromId || !this.transferencia.toId || !this.transferencia.amount) {
      this.mensagem = 'Por favor, preencha todos os campos.';
      this.sucesso = false;
      return;
    }

    this.service.transferir(this.transferencia as any).subscribe({
      next: (res) => {
        this.mensagem = res;
        this.sucesso = true;
        this.carregarBeneficios(); // Atualiza a tabela para mostrar os saldos modificados
        this.transferencia = { fromId: null, toId: null, amount: null }; // Limpa o formulário
      },
      error: (err) => {
        // Pega a mensagem de erro que disparamos lá no EJB (ex: Saldo insuficiente)
        this.mensagem = err.error || 'Erro ao realizar a transferência.';
        this.sucesso = false;
      }
    });
  }
}
