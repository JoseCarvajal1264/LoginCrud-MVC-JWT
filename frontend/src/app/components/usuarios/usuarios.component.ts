import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UsuarioService, Usuario } from '../../services/usuario.service';

@Component({
  selector: 'app-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuarios.component.html',
  styleUrls: ['./usuarios.component.css']
})
export class UsuariosComponent implements OnInit {
  usuarios: Usuario[] = [];
  nuevo: Usuario = { username: '', password: '' };
  editando: Usuario | null = null;
  nuevaPassword: string = '';

  constructor(private usuarioService: UsuarioService) {}

  ngOnInit() {
    this.listar();
  }

  listar() {
    this.usuarioService.list().subscribe({
      next: (data) => this.usuarios = data,
      error: (err) => console.error('Error al listar usuarios', err)
    });
  }

  crear() {
    if (!this.nuevo.username || !this.nuevo.password) return;
    this.usuarioService.create(this.nuevo).subscribe({
      next: () => {
        this.nuevo = { username: '', password: '' };
        this.listar();
      },
      error: (err) => console.error('Error al crear', err)
    });
  }

  editar(usuario: Usuario) {
  this.editando = { ...usuario, password: '' };
}

  guardarEdicion() {
  if (!this.editando || !this.editando.id) return;

  // Si la contraseña está vacía, la removemos para que el backend la conserve
  if (!this.editando.password) {
    delete this.editando.password;
  }

  this.usuarioService.update(this.editando.id, this.editando).subscribe({
    next: () => {
      this.editando = null;
      this.listar();
    },
    error: (err) => console.error('Error al editar', err)
  });
}


  cancelarEdicion() {
    this.editando = null;
    this.nuevaPassword = '';
  }

  eliminar(id?: number) {
    if (!id) return;
    if (!confirm('¿Estás seguro de eliminar este usuario?')) return;
    this.usuarioService.remove(id).subscribe({
      next: () => this.listar(),
      error: (err) => console.error('Error al eliminar', err)
    });
  }
}
