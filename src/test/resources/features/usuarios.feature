@ReqresAPI
Feature: Gestion de Usuarios en ReqRes API
  Como usuario del sistema
  Quiero realizar operaciones CRUD sobre usuarios
  Para validar el correcto funcionamiento de la API

  Background:
    Given que la API de ReqRes esta disponible

  @ListarUsuarios
  Scenario: Listar usuarios exitosamente
    Given que consulto el endpoint de usuarios en la pagina 2
    When obtengo la lista de usuarios
    Then el codigo de estado de la respuesta debe ser 200
    And la respuesta debe contener al menos 1 usuario
    And el campo "data" no debe estar vacio

  @RegistrarUsuario
  Scenario: Registrar un nuevo usuario exitosamente
    Given que tengo los datos de un nuevo usuario con email "eve.holt@reqres.in" y password "pistol"
    When envio la solicitud de registro
    Then el codigo de estado de la respuesta debe ser 200
    And la respuesta debe contener el campo "id"
    And la respuesta debe contener el campo "token"

  @RegistroFallido
  Scenario: Intentar registrar un usuario sin datos obligatorios
    Given que tengo un usuario sin password con email "sydney@fife"
    When envio la solicitud de registro incompleta
    Then el codigo de estado de la respuesta debe ser 400
    And la respuesta debe contener un mensaje de error
    And el campo "error" debe contener "Missing password"

  @ActualizarUsuario
  Scenario: Actualizar informacion de un usuario existente
    Given que existe un usuario con id 2
    When actualizo el nombre a "morpheus" y el trabajo a "zion resident"
    Then el codigo de estado de la respuesta debe ser 200
    And la respuesta debe contener el nombre actualizado "morpheus"
    And la respuesta debe contener el trabajo actualizado "zion resident"
    And la respuesta debe contener el campo "updatedAt"

  @EliminarUsuario
  Scenario: Eliminar un usuario exitosamente
    Given que existe un usuario con id 2
    When envio la solicitud de eliminacion del usuario
    Then el codigo de estado de la respuesta debe ser 204
    And la respuesta debe estar vacia