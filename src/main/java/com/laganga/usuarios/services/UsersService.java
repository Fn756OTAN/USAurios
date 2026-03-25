package com.laganga.usuarios.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.laganga.usuarios.dto.MessageResponseDTO;
import com.laganga.usuarios.dto.UsersRequestDTO;
import com.laganga.usuarios.dto.UsersResponseDTO;
import com.laganga.usuarios.entity.Users;
import com.laganga.usuarios.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;

    /**
     * Este metodo es para crear un usuario
     * @param request datos del usuario a crear
     * @return MessageResponseDTO objeto de respuesta que contiene un mensaje
     */
    public MessageResponseDTO createUser(UsersRequestDTO request) {
        MessageResponseDTO response = new MessageResponseDTO();

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        usersRepository.save(user);

        response.setMessage("Usuario creado correctamente");
        return response;
    }

    /**
     * Este metodo es para obtener todos los usuarios
     * @return List<UsersResponseDTO> lista de usuarios
     */
    public List<UsersResponseDTO> getUsers() {
        List<Users> usersFound = usersRepository.findAll();
        List<UsersResponseDTO> response = new ArrayList<>();

        for (Users userFound : usersFound) {
            UsersResponseDTO user = new UsersResponseDTO();
            user.setId(userFound.getId());
            user.setUsername(userFound.getUsername());
            user.setEmail(userFound.getEmail());
            response.add(user);
        }

        return response;
    }

    /**
     * Este metodo es para buscar un usuario por su id
     * @param id id del usuario a buscar
     * @return UsersResponseDTO objeto de respuesta con los datos del usuario
     */
    public UsersResponseDTO getUserById(Long id) {
        Users userFound = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        UsersResponseDTO response = new UsersResponseDTO();
        response.setId(userFound.getId());
        response.setUsername(userFound.getUsername());
        response.setEmail(userFound.getEmail());

        return response;
    }

    /**
     * Este metodo es para actualizar un usuario
     * @param id id del usuario a actualizar
     * @param request datos nuevos del usuario
     * @return MessageResponseDTO objeto de respuesta que contiene un mensaje
     */
    public MessageResponseDTO updateUser(Long id, UsersRequestDTO request) {
        MessageResponseDTO response = new MessageResponseDTO();

        Users userFound = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        userFound.setUsername(request.getUsername());
        userFound.setEmail(request.getEmail());
        usersRepository.save(userFound);

        response.setMessage("Usuario actualizado correctamente");
        return response;
    }

    /**
     * Este metodo es para eliminar un usuario
     * @param id id del usuario a eliminar
     * @return MessageResponseDTO objeto de respuesta que contiene un mensaje
     */
    public MessageResponseDTO deleteUser(Long id) {
        MessageResponseDTO response = new MessageResponseDTO();

        Users userFound = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        usersRepository.delete(userFound);

        response.setMessage("Usuario eliminado correctamente");
        return response;
    }
}