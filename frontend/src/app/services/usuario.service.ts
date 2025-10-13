import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environments/environment';
import { Observable } from 'rxjs';

export interface Usuario {
  id?: number;
  username: string;
  password?: string;
}

@Injectable({ providedIn: 'root' })
export class UsuarioService {
  private base = `${environment.apiUrl}/api/usuarios`;

  constructor(private http: HttpClient) {}

  list(): Observable<Usuario[]> { return this.http.get<Usuario[]>(this.base); }
  get(id: number): Observable<Usuario> { return this.http.get<Usuario>(`${this.base}/${id}`); }
  create(u: Usuario): Observable<Usuario> { return this.http.post<Usuario>(this.base, u); }
  update(id: number, u: Usuario): Observable<Usuario> { return this.http.put<Usuario>(`${this.base}/${id}`, u); }
  remove(id: number) { return this.http.delete(`${this.base}/${id}`); }
}
