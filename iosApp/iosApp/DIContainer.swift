// import Swinject
// import shared
//
// class DIContainer {
//     static let shared = DIContainer()
//     let container: Container
//
//     private init() {
//         container = Container()
//
//         container.register(WeatherIosUseCase.self) { r in
//             WeatherIosUseCase(repository: r.resolve(WeatherRepository.self)!)
//         }
//         container.register(WeatherViewModelWrapper.self) { r in
//             WeatherViewModelWrapper(useCase: r.resolve(WeatherIosUseCase.self)!)
//         }
//     }
//
//     func resolve<T>(_ type: T.Type) -> T? {
//         container.resolve(type)
//     }
// }
