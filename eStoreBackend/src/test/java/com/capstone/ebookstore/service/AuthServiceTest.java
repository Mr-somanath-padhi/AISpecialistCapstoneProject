// @ExtendWith(MockitoExtension.class)
// class AuthServiceTest {

//     @InjectMocks
//     private AuthService service;

//     @Mock
//     private UserRepository repository;

//     @Mock
//     private PasswordEncoder encoder;

//     @Mock
//     private JwtService jwtService;

//     @Test
//     void shouldRegisterUser() {

//         RegisterRequest request =
//                 new RegisterRequest();

//         request.setUsername("john");
//         request.setEmail("john@test.com");
//         request.setPassword("password");

//         when(repository.existsByEmail(
//                 request.getEmail()))
//                 .thenReturn(false);

//         when(encoder.encode(any()))
//                 .thenReturn("encoded");

//         when(jwtService.generateToken(any()))
//                 .thenReturn("jwt");

//         AuthResponse response =
//                 service.register(request);

//         assertNotNull(
//                 response.getToken()
//         );
//     }
// }