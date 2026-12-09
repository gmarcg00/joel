from odoo import models, fields

class Vehiculo(models.Model):
    _name = 'taller.vehiculo'
    _description = 'Vehículo del cliente'

    matricula = fields.Char(string='Matrícula', required=True)
    marca = fields.Char(string='Marca', required=True)
    modelo = fields.Char(string='Modelo', required=True)
    anio = fields.Integer(string='Año')

    cliente_id = fields.Many2one(
        comodel_name='taller.cliente',
        string='Cliente',
        required=True,
        ondelete='cascade'
    )

    reparacion_ids = fields.One2many(
        comodel_name='taller.reparacion',
        inverse_name='vehiculo_id',
        string='Reparaciones'
    )

    _sql_constraints = [
        ('unique_matricula', 'unique(matricula)', 'La matrícula debe ser única.')
    ]