package com.ativ.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ativ.entidade.Estoque;
import com.ativ.entidade.Login;
import com.ativ.repository.LoginRepository;

@Service
public class LoginService {
	
	private LoginRepository loginRepository;
	@Autowired
	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	
	 // --- NOVO MÉTODO DE AUTENTICAÇÃO ---
    public Login authenticate(String username, String password) {
        Login user = loginRepository.findByUsername(username);

        // Verifica se o usuário existe e se a senha corresponde
        if (user != null && user.getPassword().equals(password)) {
            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
            return user;
        }
        // Retorna null se a autenticação falhar
        return null;
    }

	
	public List<Login>buscaTodoLogin(){
		return loginRepository.findAll();
	}
	public Login buscaLoginById(Long id) {
		Optional <Login> Login = loginRepository.findById(id);
		return Login.orElse(null);
	}
	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}
	public Login alterarLogin (Long id, Login alterarU) {
		Optional <Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			alterarU.setId(id);
			return loginRepository.save(alterarU);
		}
		return null;
	}
	public boolean ApagarLogin(Long id) {
		Optional <Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;

	}
}


